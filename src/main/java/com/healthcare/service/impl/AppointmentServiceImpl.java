package com.healthcare.service.impl;

import com.healthcare.entity.Appointment;
import com.healthcare.entity.Patient;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    @Override
    public Appointment createAppointment(Appointment appointment) {
        if (appointment.getDoctorName() == null || appointment.getAppointmentDate() == null) {
            throw new IllegalArgumentException("Doctor name and appointment date are required");
        }

        Patient patient = patientRepository.findById(appointment.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found with id: "
                        + appointment.getPatient().getId()));
        appointment.setPatient(patient);

        // Business rule: prevent overlapping appointments
        if (appointmentRepository.existsByPatientIdAndAppointmentDate(
                patient.getId(), appointment.getAppointmentDate())) {
            throw new RuntimeException("Patient already has an appointment at this time");
        }

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment updateAppointment(Long id, Appointment updated) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));

        // Check patient existence
        Patient patient = patientRepository.findById(updated.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found with id: "
                        + updated.getPatient().getId()));

        // Business rule: prevent overlapping appointments (ignore current one)
        boolean overlapping = appointmentRepository.existsByPatientIdAndAppointmentDate(
                patient.getId(), updated.getAppointmentDate());

        if (overlapping && !appointment.getAppointmentDate().equals(updated.getAppointmentDate())) {
            throw new RuntimeException("Patient already has an appointment at this time");
        }

        appointment.setDoctorName(updated.getDoctorName());
        appointment.setAppointmentDate(updated.getAppointmentDate());
        appointment.setNotes(updated.getNotes());
        appointment.setPatient(patient);

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
    }

    @Override
    public List<Appointment> getUpcomingAppointments() {
        return appointmentRepository.findByAppointmentDateAfter(java.time.LocalDateTime.now());
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    @Override
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found with id: " + id);
        }
        appointmentRepository.deleteById(id);
    }
}