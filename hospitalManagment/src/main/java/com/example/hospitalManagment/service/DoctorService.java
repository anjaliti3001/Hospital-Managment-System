package com.example.hospitalManagment.service;

import com.example.hospitalManagment.dto.DoctorResponseDto;
import com.example.hospitalManagment.dto.OnboardDoctorRequestDto;
import com.example.hospitalManagment.entity.Doctor;
import com.example.hospitalManagment.entity.User;
import com.example.hospitalManagment.entity.type.RoleType;
import com.example.hospitalManagment.repository.DoctorRepository;
import com.example.hospitalManagment.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public DoctorResponseDto onBoardNewDoctor(OnboardDoctorRequestDto onBoardDoctorRequestDto) {
        User user = userRepository.findById(onBoardDoctorRequestDto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (doctorRepository.existsById(onBoardDoctorRequestDto.getUserId())) {
            throw new IllegalArgumentException("Already a doctor");
        }

        Doctor doctor = Doctor.builder()
                .name(onBoardDoctorRequestDto.getName())
                .specialization(onBoardDoctorRequestDto.getSpecialization())
                .user(user)
                .build();

        user.getRoles().add(RoleType.DOCTOR);

        Doctor saved = doctorRepository.save(doctor);
        return convertToDto(saved);
    }

    // ------------------------------------
    // Manual DTO Mapping (instead of ModelMapper)
    // ------------------------------------
    private DoctorResponseDto convertToDto(Doctor doctor) {
        DoctorResponseDto dto = new DoctorResponseDto();

        dto.setId(doctor.getId());
        dto.setName(doctor.getName());
        dto.setSpecialization(doctor.getSpecialization());



        return dto;
    }
}
