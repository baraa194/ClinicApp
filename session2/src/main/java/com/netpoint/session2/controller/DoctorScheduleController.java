package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.DoctorScheduleRequestDTO;
import com.netpoint.session2.DTO.DoctorScheduleResponseDTO;
import com.netpoint.session2.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor-schedules")
public class DoctorScheduleController {
    @Autowired
    private DoctorScheduleService doctorScheduleService;

    @PostMapping
    public ResponseEntity<DoctorScheduleResponseDTO> create(@RequestBody DoctorScheduleRequestDTO request) {
        return new ResponseEntity<>(doctorScheduleService.create(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorScheduleResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorScheduleService.getById(id));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<DoctorScheduleResponseDTO>> getByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(doctorScheduleService.getByDoctorId(doctorId));
    }
}
