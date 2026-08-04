package com.netpoint.session2.Mapper;


import com.netpoint.session2.DTO.AppointmentRequestDTO;
import com.netpoint.session2.DTO.AppointmentResponseDTO;
import com.netpoint.session2.model.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(source = "doctorId",target = "doctor.id")
    @Mapping(source = "patientId",target = "patient.id")
    @Mapping(ignore = true,target = "id")
    @Mapping(ignore=true,target = "createdAt")
    @Mapping(target = "status", expression = "java(com.netpoint.session2.Enum.AppointmentStatus.PENDING)")

    Appointment toEntity(AppointmentRequestDTO appointmentrequestdto);
    @Mapping(source = "doctor.id",target = "doctorId")
    @Mapping(source = "patient.id",target = "patientId")

    AppointmentResponseDTO toDTO(Appointment appointment);
}
