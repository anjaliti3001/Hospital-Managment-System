package com.example.hospitalManagment.service;

import com.example.hospitalManagment.dto.PatientResponseDto;
import com.example.hospitalManagment.entity.Patient;
import com.example.hospitalManagment.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponseDto getPatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient Not Found with id: " + patientId));

        return convertToDto(patient);
    }

    public List<PatientResponseDto> getAllPatients(Integer pageNumber, Integer pageSize) {
        return patientRepository.findAllPatients(PageRequest.of(pageNumber, pageSize))
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // -----------------------------
    // MANUAL MAPPING METHOD
    // -----------------------------
    private PatientResponseDto convertToDto(Patient patient) {
        PatientResponseDto dto = new PatientResponseDto();

        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setBirthDate(patient.getBirthDate());
        dto.setGender(patient.getGender());
        dto.setBloodGroup(patient.getBloodGroup());


        // If your PatientResponseDto contains additional fields, map them too.

        return dto;
    }
}
