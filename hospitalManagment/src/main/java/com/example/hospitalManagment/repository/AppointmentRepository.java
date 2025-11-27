package com.example.hospitalManagment.repository;

import com.example.hospitalManagment.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
