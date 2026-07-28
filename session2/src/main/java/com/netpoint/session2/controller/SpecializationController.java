package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.CreateSpecializationDTO;
import com.netpoint.session2.DTO.SpecializationResponseDTO;
import com.netpoint.session2.service.SpecializationService;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spec")
public class SpecializationController {
    @Autowired
    SpecializationService specializationService;

    @PostMapping
    public ResponseEntity<SpecializationResponseDTO> addSpecialization(@RequestBody CreateSpecializationDTO createSpecializationDTO) {
        SpecializationResponseDTO response=specializationService.CreateSpecialization( createSpecializationDTO );

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<List<SpecializationResponseDTO>> getSpecializations() {
        List<SpecializationResponseDTO> responses=specializationService.findallSpecs();
        return ResponseEntity.ok(responses);
    }


}
