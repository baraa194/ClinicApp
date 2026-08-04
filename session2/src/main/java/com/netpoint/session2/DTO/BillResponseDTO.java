package com.netpoint.session2.DTO;

import com.netpoint.session2.Enum.PaymentMethod;
import com.netpoint.session2.Enum.PaymentStatus;
import com.netpoint.session2.model.Appointment;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data // @getter @setter
public class BillResponseDTO {
    private Long id;

    private Long appointmentId;


    private BigDecimal totalAmount;

    private PaymentStatus paymentStatus;

    private PaymentMethod paymentMethod;


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;
}
