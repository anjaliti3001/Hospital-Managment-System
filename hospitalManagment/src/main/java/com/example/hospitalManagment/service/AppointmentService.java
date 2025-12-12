package com.example.hospitalManagment.service;

import com.example.hospitalManagment.dto.AppointmentResponseDto;
import com.example.hospitalManagment.dto.CreateAppointmentRequestDto;
import com.example.hospitalManagment.dto.DoctorResponseDto;
import com.example.hospitalManagment.entity.Appointment;
import com.example.hospitalManagment.entity.Doctor;
import com.example.hospitalManagment.entity.Patient;
import com.example.hospitalManagment.repository.AppointmentRepository;
import com.example.hospitalManagment.repository.DoctorRepository;
import com.example.hospitalManagment.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    // ---------------------------------------------------
    // ⭐ CREATE NEW APPOINTMENT
    // ---------------------------------------------------
    @Transactional
    @Secured("ROLE_PATIENT")
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto dto) {

        Long doctorId = dto.getDoctorId();
        Long patientId = dto.getPatientId();

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with ID: " + patientId));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with ID: " + doctorId));

        Appointment appointment = Appointment.builder()
                .reason(dto.getReason())
                .appointmentTime(dto.getAppointmentTime())
                .patient(patient)
                .doctor(doctor)
                .build();

        patient.getAppointment().add(appointment); // maintain bidirectional consistency

        Appointment saved = appointmentRepository.save(appointment);
        return convertToDto(saved);
    }

    // ---------------------------------------------------
    // ⭐ REASSIGN DOCTOR
    // ---------------------------------------------------
    @Transactional
    @PreAuthorize("hasAuthority('appointment:write') or #doctorId == authentication.principal.id")
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow();

        appointment.setDoctor(doctor);
        doctor.getAppointment().add(appointment); // maintain consistency

        return appointment;
    }

    @PreAuthorize("hasRole('ADMIN') OR (hasRole('DOCTOR') AND #doctorId == authentication.principal.id)")
    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow();

        return doctor.getAppointment()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private AppointmentResponseDto convertToDto(Appointment appointment) {

        AppointmentResponseDto dto = new AppointmentResponseDto();
        dto.setId(appointment.getId());
        dto.setAppointmentTime(appointment.getAppointmentTime());
        dto.setReason(appointment.getReason());

        // Map nested DoctorResponseDto
        if (appointment.getDoctor() != null) {
            DoctorResponseDto doctorDto = new DoctorResponseDto();
            doctorDto.setId(appointment.getDoctor().getId());
            doctorDto.setName(appointment.getDoctor().getName());
            doctorDto.setSpecialization(appointment.getDoctor().getSpecialization());

            dto.setDoctor(doctorDto);
        }

        return dto;
    }
}
