package com.netpoint.session2.service;

import com.netpoint.session2.DTO.CreateSpecializationDTO;
import com.netpoint.session2.DTO.SpecializationResponseDTO;
import com.netpoint.session2.model.Specializtions;
import com.netpoint.session2.repository.SpecializationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecializationService {
    @Autowired
    private SpecializationRepo specRepo;
    //response data --> id,name,description
    // request data --> name,description
    public SpecializationResponseDTO CreateSpecialization(CreateSpecializationDTO createSpecializationDTO)
    {
        // save spec in db
        Specializtions spec = new Specializtions();
        spec.setName(createSpecializationDTO.getName());
        spec.setDescription(createSpecializationDTO.getDescription());

        Specializtions savedspec=specRepo.save(spec);
        SpecializationResponseDTO responsedto=new SpecializationResponseDTO();
        responsedto.setId(savedspec.getId());
        responsedto.setName(savedspec.getName());
        responsedto.setDescription(savedspec.getDescription());
        return responsedto;


    }

    public List<SpecializationResponseDTO> findallSpecs()
    {
        return specRepo.findAll().stream()
                .map(specialization->
                        {
                            SpecializationResponseDTO response=new  SpecializationResponseDTO();
                                    response.setId(specialization.getId());
                                     response.setName(specialization.getName());
                                     response.setDescription(specialization.getDescription());
                                     return response;

                        }
                        ).toList();

    }



}
