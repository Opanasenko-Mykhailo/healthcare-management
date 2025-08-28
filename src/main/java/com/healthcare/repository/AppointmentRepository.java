package com.healthcare.repository;

import com.healthcare.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Find all appointments for a given patient
    List<Appointment> findByPatientId(Long patientId);

    // Find appointments by doctor name
    List<Appointment> findByDoctorName(String doctorName);

    // Upcoming appointments after now
    List<Appointment> findByAppointmentDateAfter(LocalDateTime now);

    // Check if patient has overlapping appointments at the same time
    boolean existsByPatientIdAndAppointmentDate(Long patientId, LocalDateTime appointmentDate);
}