package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.BillAnalyticsSummary;
import com.netpoint.session2.DTO.BillResponseDTO;
import com.netpoint.session2.DTO.payRequestDTO;
import com.netpoint.session2.Enum.PaymentStatus;
import com.netpoint.session2.service.BillService;
import com.netpoint.session2.service.StripeService;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;
   @Autowired
   private StripeService stripeService;



    @PostMapping("/appointment/{id}")
  public ResponseEntity<BillResponseDTO> generateBill(@PathVariable Long id){

        return ResponseEntity.ok(billService.generateBill(id));
    }
    @PutMapping("pay/{id}")
    public ResponseEntity<BillResponseDTO> payBill(@PathVariable Long id,@RequestBody payRequestDTO payRequestDTO){

        return ResponseEntity.ok(billService.payBill(payRequestDTO,id));
    }
    @GetMapping("/patient/{id}")
    public ResponseEntity<List<BillResponseDTO>> findAllBillsByPatient(@PathVariable Long id){

        return ResponseEntity.ok(billService.findBillsByPatientId(id));
    }
    @GetMapping("/appointment/{id}")
    public ResponseEntity<BillResponseDTO> findByAppointment(@PathVariable Long id){

        return ResponseEntity.ok(billService.findByAppointment(id));
    }

    @GetMapping("/payment-status")
    public ResponseEntity<List<BillResponseDTO>> findAllBillsByPaymentStatus(@RequestParam PaymentStatus status){

        return ResponseEntity.ok(billService.findBypaymentStatus(status));
    }

    @GetMapping("/bills-summary")
    public ResponseEntity<BillAnalyticsSummary> getanalyticsSummary()
    {
        return ResponseEntity.ok(billService.findPaymentSummary());
    }
    @PostMapping("/checkout/{billId}")
    public ResponseEntity<Map<String, String>> createCheckoutSession(@PathVariable Long billId) {
        try {
            String checkoutUrl = stripeService.createStripeSession(billId);
            return ResponseEntity.ok(Map.of("checkoutUrl", checkoutUrl));
        } catch (StripeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/stripe/webhook")
    public ResponseEntity<String> handleStripeWebhook(
            @RequestBody String payload,
            @RequestHeader(value = "Stripe-Signature", required = false) String sigHeader) {

        try {

            if (sigHeader == null || sigHeader.isBlank()) {
                sigHeader = "TEST_MODE";
            }

            stripeService.processWebhook(payload, sigHeader);
            return ResponseEntity.ok("Webhook processed successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Webhook error: " + e.getMessage());
        }
    }

}
