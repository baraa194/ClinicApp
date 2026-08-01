package com.netpoint.session2.DTO;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentRequestDTO {

    private LocalDate appointmentDate;
    private LocalDateTime appointmentTime;
    private Long doctorId;
    private int patientId;

}
