package com.netpoint.session2.controller;

import com.netpoint.session2.DTO.DoctorDTO;
import com.netpoint.session2.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public ResponseEntity<List<DoctorDTO>> getDoctors(@RequestParam(required = false) Boolean active, @RequestParam(required = false) Long specId) {
        List<DoctorDTO> doctors=doctorService.findAllDocsActiveAndspecId(active, specId);
        return ResponseEntity.ok(doctors);


    }
    @GetMapping("{id}")
    public ResponseEntity<DoctorDTO> getDocById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.findDocByID(id));

    }


}
