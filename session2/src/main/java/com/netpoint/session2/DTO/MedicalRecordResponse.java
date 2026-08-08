package com.netpoint.session2.DTO;

import com.netpoint.session2.model.Appointment;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MedicalRecordResponse {

    private Long id;

    private Long appointmentId;
    private String diagnosis;
  private String patientName;
  private String doctorName;
  private String prescription;
    private LocalDate createdAt;

}
