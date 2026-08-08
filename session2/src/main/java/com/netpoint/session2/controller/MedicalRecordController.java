package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.MedicalRecordResponse;
import com.netpoint.session2.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/medical-records")
public class MedicalRecordController {

    @Autowired
    MedicalRecordService medicalRecordService;

    @GetMapping("/patient/{id}")
    public ResponseEntity<List<MedicalRecordResponse>> findAllMedicalRecordsBypatient(@PathVariable Integer id) {

      return ResponseEntity.ok(medicalRecordService.findByAppointmentPatientId(id));

    }
    @GetMapping("/doctor/{id}")
    public ResponseEntity<List<MedicalRecordResponse>> findAllMedicalRecordsBydoctor(@PathVariable Long id) {

        return ResponseEntity.ok(medicalRecordService.findByAppointmentDoctorId(id));

    }
    @GetMapping("/prescription/patient/{id}")
    public ResponseEntity<List<String>> findAllPrescriptionsBypatient(@PathVariable Integer id) {
        return ResponseEntity.ok(medicalRecordService.getPrescriptionsByPatirntId(id));
    }
}
