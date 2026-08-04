package com.netpoint.session2.service;

import com.netpoint.session2.DTO.BillAnalyticsSummary;
import com.netpoint.session2.DTO.BillResponseDTO;
import com.netpoint.session2.DTO.payRequestDTO;
import com.netpoint.session2.Enum.AppointmentStatus;
import com.netpoint.session2.Enum.PaymentStatus;
import com.netpoint.session2.Mapper.BillMapper;
import com.netpoint.session2.model.Appointment;
import com.netpoint.session2.model.Bill;
import com.netpoint.session2.repository.AppointmentRepo;
import com.netpoint.session2.repository.BillRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BillService {
    @Autowired
    AppointmentRepo appointmentRepo;
    @Autowired
    BillRepo billRepo;
    @Autowired
    BillMapper billMapper;

    @Transactional
    public BillResponseDTO generateBill(Long appointmentId)
    {
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("appointment not found"));
        //check if bill of appointment generated
        billRepo.findByAppointmentId(appointmentId).ifPresent(b->
        {
            throw new RuntimeException("bill already exists");
        });


            appointment.setStatus(AppointmentStatus.COMPLETED);

        BigDecimal total=appointment.getDoctor().getConsultationFee();
        Bill bill =new Bill();
        bill.setAppointment(appointment);
        bill.setPaymentStatus(PaymentStatus.PENDING);
        bill.setCreatedAt(LocalDateTime.now());
        bill.setTotalAmount(total);
        Bill savedBill=billRepo.save(bill);


        return billMapper.toDTO(savedBill);
    }

    @Transactional
    public BillResponseDTO payBill(payRequestDTO RequestDTO,Long BillId)
    {
     Bill bill=billRepo.findById(BillId)
                .orElseThrow(() -> new RuntimeException("bill not found"));


        if(bill.getPaymentStatus()==PaymentStatus.PAID)
        {
            throw new RuntimeException("bill already paid");
        }

        bill.setPaymentStatus(PaymentStatus.PAID);
        bill.setUpdatedAt(LocalDateTime.now());
        bill.setPaymentMethod(RequestDTO.getPaymentMethod());

        Bill savedBill=billRepo.save(bill);
        return billMapper.toDTO(savedBill);


    }

    public List<BillResponseDTO> findBillsByPatientId(Long patientId)
    {
        List<Bill> bills= billRepo.findByAppointmentPatientId(patientId);

        return billMapper.toDtoList(bills);


    }

    public BillResponseDTO findByAppointment(Long appointmentId)
    {

        Bill bill=billRepo.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new RuntimeException("bill not found"));
        return billMapper.toDTO(bill);
    }

   public List<BillResponseDTO> findBypaymentStatus(PaymentStatus status)
   {
     List<Bill> bills=billRepo.findByPaymentStatus(status);
     return billMapper.toDtoList(bills);

   }
   public BillAnalyticsSummary findPaymentSummary(){

        return billRepo.getAnalyticsSummary();
   }





}
