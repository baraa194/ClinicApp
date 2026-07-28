package com.netpoint.session2.controller;

import com.netpoint.session2.model.Patient;
import com.netpoint.session2.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient savePatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);

    }
    @GetMapping("{id}")// in path url
    // patient/2
    public ResponseEntity<?> getPatientById(@PathVariable int id) {

        Patient patient =patientService.findPatientById(id);
        if(patient==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(patient);

    }
    @GetMapping
    public List<Patient>  getPatients() {
        return patientService.findAllPatients();
    }
    @GetMapping("/getnames")
    //query string --> query or search about data
    /// patient?age=10
    public List<String> getnamesbyagegreaterthan(@RequestParam int age)
    {
        return patientService.findPatientNamesByageGreaterThan(age);
    }
    @DeleteMapping("{id}")
    public void deletePatient(@PathVariable int id ) {
        patientService.deletePatient(id);
        System.out.println("Delete patient successfully");
    }
   /* @PutMapping("{id}")
    public Patient updatePatient(@RequestBody Patient patient, @PathVariable int id) {
        return patientService.updatePatient(id,patient);


    }*/
    @GetMapping("/allActivePatients")
    public Map<String,Integer> findallActivePatients()
    {
        return patientService.findactivePatientsCount();
    }
    @GetMapping("/allpatients")
    public Map<String,Long> findallPatients()
    {
        return patientService.findallPatientsCount();
    }






}
