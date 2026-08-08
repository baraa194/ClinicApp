package com.netpoint.session2.service;

import com.netpoint.session2.model.Patient;
import com.netpoint.session2.repository.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PatientService {
    @Autowired
    private PatientRepo patientRepo;


    public Patient savePatient(Patient patient) {
        return patientRepo.save(patient);
    }
    public Patient findPatientById(int id) {
        return patientRepo.findById(id).orElseThrow(() ->
                new RuntimeException("Patient not found"));
    }
 public List<Patient> findAllPatients() {

        return patientRepo.findAll();
 }
 // streams-->piplining==methodchaining--->new list
    //filter-->sort-->map(transformation)-->new list
 public List<String> findPatientNamesByageGreaterThan(int age) {

     return patientRepo.findPatientNamesByageGreaterThan(age);

 }


 /*public Patient updatePatient(int id,Patient patient) {


        return patientRepo.updatePatient(id,patient);
 }*/

 public void deletePatient(int id) {
        patientRepo.deleteById(id);
 }
 // active patients : 9 --> map

 public Map<String,Integer> findactivePatientsCount()
 {
     int allactive=patientRepo.findActivePatientsCount();
     Map<String,Integer> map = new HashMap<>();
     map.put("Active Patients",allactive);

     return map;
 }
 public Map<String,Long> findallPatientsCount()
 {
     long allPatients=patientRepo.count();
     Map<String,Long> map = new HashMap<>();
     map.put("All Patients",allPatients);
     return map;
 }













}
