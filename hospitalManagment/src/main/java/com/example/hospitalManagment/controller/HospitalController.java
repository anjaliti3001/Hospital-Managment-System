package com.example.hospitalManagment.controller;

import com.example.hospitalManagment.dto.DoctorResponseDto;
import com.example.hospitalManagment.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class HospitalController {
    private final DoctorService doctorService;

    public HospitalController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
}
