package com.netpoint.session2.service;

import com.netpoint.session2.DTO.DoctorScheduleRequestDTO;
import com.netpoint.session2.DTO.DoctorScheduleResponseDTO;
import com.netpoint.session2.model.Doctor;
import com.netpoint.session2.model.DoctorSchedule;
import com.netpoint.session2.repository.DoctorRepo;
import com.netpoint.session2.repository.DoctorScheduleRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorScheduleService {

    @Autowired
    private DoctorScheduleRepo scheduleRepo;
    @Autowired
    private DoctorRepo doctorRepo;
    public DoctorScheduleResponseDTO create(DoctorScheduleRequestDTO request) {
        Doctor doctor = doctorRepo.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setDoctor(doctor);
        schedule.setDayOfWeek(request.getDayOfWeek());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());


        DoctorSchedule saved = scheduleRepo.save(schedule);
        return mapToDto(saved);
    }

    public DoctorScheduleResponseDTO getById(Long id) {
        DoctorSchedule schedule = scheduleRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
        return mapToDto(schedule);
    }


    public List<DoctorScheduleResponseDTO> getByDoctorId(Long doctorId) {
        return scheduleRepo.findByDoctorId(doctorId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private DoctorScheduleResponseDTO mapToDto(DoctorSchedule schedule) {
        return DoctorScheduleResponseDTO.builder()
                .id(schedule.getId())
                .doctorId(schedule.getDoctor().getId())
                .dayOfWeek(schedule.getDayOfWeek())
                .startTime(schedule.getStartTime())
                .endTime(schedule.getEndTime())
                .build();
    }

}
