package com.netpoint.session2.Mapper;

import com.netpoint.session2.DTO.BillResponseDTO;
import com.netpoint.session2.model.Bill;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BillMapper {

    @Mapping(source="appointment.id",target="appointmentId")
    BillResponseDTO toDTO(Bill bill);

    List<BillResponseDTO> toDtoList(List<Bill> bills);
}
