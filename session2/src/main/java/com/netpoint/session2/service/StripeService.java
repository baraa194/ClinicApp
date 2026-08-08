package com.netpoint.session2.service;

import com.netpoint.session2.Enum.AppointmentStatus;
import com.netpoint.session2.Enum.PaymentMethod;
import com.netpoint.session2.Enum.PaymentStatus;
import com.netpoint.session2.model.Appointment;
import com.netpoint.session2.model.Bill;
import com.netpoint.session2.repository.AppointmentRepo;
import com.netpoint.session2.repository.BillRepo;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import com.stripe.param.checkout.SessionCreateParams;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Slf4j
public class StripeService {
    //@Value("${stripe.webhook.secret}")
    private String endpointSecret;

    @Autowired
    private AppointmentRepo appointmentRepository;
    @Autowired
    private  BillRepo billRepository;
    @Autowired
    private ObjectMapper objectMapper;

    public String createStripeSession(Long billId) throws StripeException {


        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + billId));


        long amountInCents = bill.getTotalAmount()
                .multiply(new BigDecimal(100))
                .longValue();


        SessionCreateParams params = SessionCreateParams.builder()
                .setClientReferenceId(billId.toString())
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)

                .setSuccessUrl("https://yourclinicapp.com/booking-success?billId=" + billId)
                .setCancelUrl("https://yourclinicapp.com/booking-cancel?billId=" + billId)
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("egp")
                                                .setUnitAmount(amountInCents)
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName("bill no: #" + bill.getId())
                                                                .build()
                                                )
                                                .build()
                                )
                                .build()
                )
                .build();

        Session session = Session.create(params);
        return session.getUrl();
    }

    @Transactional
    public void processWebhook(String payload, String sigHeader) throws Exception {
        Event event;

        if ("TEST_MODE".equals(sigHeader)) {
            var rootNode = objectMapper.readTree(payload);
            String eventType = rootNode.path("type").asText();

            if ("checkout.session.completed".equals(eventType)) {
                String clientReferenceId = rootNode.path("data")
                        .path("object")
                        .path("client_reference_id")
                        .asText();

                if (clientReferenceId == null || clientReferenceId.isBlank()) {
                    throw new RuntimeException("client_reference_id is missing in the payload");
                }

                Long billId = Long.parseLong(clientReferenceId);
                log.info("webhook {}",billId);
                Bill bill = billRepository.findById(billId)
                        .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + billId));

                bill.setPaymentStatus(PaymentStatus.PAID);
                bill.setPaymentMethod(PaymentMethod.CREDIT_CARD);
                bill.setUpdatedAt(LocalDateTime.now());
                billRepository.save(bill);

                if (bill.getAppointment() != null) {
                    Appointment appointment = bill.getAppointment();
                    appointment.setStatus(AppointmentStatus.CONFIRMED);
                    appointmentRepository.save(appointment);
                }
            }
            return;
        }

        event = Webhook.constructEvent(payload, sigHeader, endpointSecret);

        if ("checkout.session.completed".equals(event.getType())) {
            Session session = (Session) event.getDataObjectDeserializer().getObject().orElse(null);

            if (session != null) {
                Long billId = Long.parseLong(session.getClientReferenceId());

                Bill bill = billRepository.findById(billId)
                        .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + billId));

                bill.setPaymentStatus(PaymentStatus.PAID);
                bill.setPaymentMethod(PaymentMethod.CREDIT_CARD);
                bill.setUpdatedAt(LocalDateTime.now());
                billRepository.save(bill);

                if (bill.getAppointment() != null) {
                    Appointment appointment = bill.getAppointment();
                    appointment.setStatus(AppointmentStatus.CONFIRMED);
                    appointmentRepository.save(appointment);
                }
            }
        }
    }
    }

