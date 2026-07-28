package com.netpoint.session2.service;

import com.netpoint.session2.DTO.DoctorDTO;
import com.netpoint.session2.model.Doctor;
import com.netpoint.session2.repository.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepo doctorRepo;


    public List<DoctorDTO> findAllDocsActiveAndspecId(Boolean isActive,Long specId) {
        List<Doctor> doctors=new ArrayList<>();
        if(isActive!=null && specId!=null){
           doctors =doctorRepo.findallDocsActiveAndspecId(isActive,specId);
        }
        else{
           doctors =doctorRepo.findAll();
        }

        return doctors.stream().map(doctor -> {
            DoctorDTO doctorDTO = new DoctorDTO();
            doctorDTO.setId(doctor.getId());
            doctorDTO.setName(doctor.getName());
            doctorDTO.setActive(doctor.isActive());
            doctorDTO.setConsultationFee(doctor.getConsultationFee());
            doctorDTO.setCreatedAt(doctor.getCreatedAt());
            doctorDTO.setSpecializationName(doctor.getSpecializtion().getName());
            return doctorDTO;

        }).toList();


    }

    public DoctorDTO findDocByID(Long id) {
        Doctor doc=doctorRepo.findById(id).get();
        DoctorDTO doctorDTO = new DoctorDTO();
        doctorDTO.setId(doc.getId());
        doctorDTO.setName(doc.getName());
        doctorDTO.setActive(doc.isActive());
        doctorDTO.setConsultationFee(doc.getConsultationFee());
        doctorDTO.setCreatedAt(doc.getCreatedAt());
        doctorDTO.setSpecializationName(doc.getSpecializtion().getName());
        return doctorDTO;


    }

}
