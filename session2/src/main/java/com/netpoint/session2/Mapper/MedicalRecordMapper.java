package com.netpoint.session2.Mapper;

import com.netpoint.session2.DTO.MedicalRecordResponse;
import com.netpoint.session2.model.MedicalRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MedicalRecordMapper {

    @Mapping(source="appointment.id",target="appointmentId")
    @Mapping(source="appointment.patient.name",target="patientName")
    @Mapping(source="appointment.doctor.name",target="doctorName")
    MedicalRecordResponse  toMedicalRecordResponse(MedicalRecord medicalRecord);

    List<MedicalRecordResponse> toMedicalRecordResponseList(List<MedicalRecord> medicalRecordList);
}
