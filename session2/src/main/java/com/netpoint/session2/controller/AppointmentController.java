package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.AppointmentRequestDTO;
import com.netpoint.session2.DTO.AppointmentResponseDTO;
import com.netpoint.session2.model.Appointment;
import com.netpoint.session2.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> createAppointment(@RequestBody AppointmentRequestDTO appointment){

        if(appointment==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(appointmentService.saveAppointment(appointment));

    }
    @GetMapping("/patient/{id}")
    public ResponseEntity<List<AppointmentResponseDTO>> findByPatientId(@PathVariable Integer id){


        return ResponseEntity.ok(appointmentService.getAllAppointmentsForPatient(id));
    }


    @GetMapping("/doctor/{id}")
    public ResponseEntity<List<AppointmentResponseDTO>> findByDoctorId(@PathVariable Long id){


        return ResponseEntity.ok(appointmentService.findAppointmentByDoctorId(id));
    }
    @GetMapping("/availableSlots/doctor/{id}")
   public ResponseEntity<List<LocalTime>> findByAvailableSlots(@PathVariable Long id,@RequestParam LocalDate date){

        return ResponseEntity.ok(appointmentService.getAvailableSlots(id,date));
    }

    @GetMapping("/today")
   public ResponseEntity<List<AppointmentResponseDTO>> findByToday(){
        return ResponseEntity.ok(appointmentService.findAppointmentsForToday());

    }
}
