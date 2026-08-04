package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.BillAnalyticsSummary;
import com.netpoint.session2.DTO.BillResponseDTO;
import com.netpoint.session2.DTO.payRequestDTO;
import com.netpoint.session2.Enum.PaymentStatus;
import com.netpoint.session2.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;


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

}
