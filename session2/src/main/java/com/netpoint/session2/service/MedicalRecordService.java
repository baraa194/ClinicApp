package com.netpoint.session2.service;

import com.netpoint.session2.DTO.MedicalRecordResponse;
import com.netpoint.session2.Exceptions.PatientNotFoundException;
import com.netpoint.session2.Mapper.MedicalRecordMapper;
import com.netpoint.session2.model.MedicalRecord;
import com.netpoint.session2.repository.DoctorRepo;
import com.netpoint.session2.repository.MedicalRecordRepo;
import com.netpoint.session2.repository.PatientRepo;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepo medicalRecordRepo;
    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private DoctorRepo doctorRepo;
    @Autowired
    private MedicalRecordMapper  medicalRecordMapper;



    public List<MedicalRecordResponse> findByAppointmentPatientId(Integer patientId) {
    log.info("patient id of medical record is {}", patientId);

        if(!patientRepo.existsById(patientId))
        {
           throw new PatientNotFoundException("patient not found");
        }

        List<MedicalRecord> records=medicalRecordRepo.findByAppointmentPatientId(patientId);

        return  medicalRecordMapper.toMedicalRecordResponseList(records);
    }
    public List<MedicalRecordResponse> findByAppointmentDoctorId(Long doctorId) {
        log.info("doctor id of medical record is {}", doctorId);

        if(!doctorRepo.existsById(doctorId))
        {
            throw new RuntimeException("patientId not found");
        }

        List<MedicalRecord> records=medicalRecordRepo.findByAppointmentDoctorId(doctorId);

        return  medicalRecordMapper.toMedicalRecordResponseList(records);
    }

    public List<String> getPrescriptionsByPatirntId(Integer patientId){

        log.info("patient id of prescription is {}", patientId);
        if(!patientRepo.existsById(patientId))
        {
            throw new RuntimeException("patientId not found");
        }

        List<MedicalRecord>  records=medicalRecordRepo.findByAppointmentPatientId(patientId);

        return records.stream().map(MedicalRecord::getPrescription)
                .filter(prescription->prescription!=null)
                .toList();

    }



}
