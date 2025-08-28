package com.healthcare.service;

import com.healthcare.entity.Appointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    Appointment createAppointment(Appointment appointment);

    Appointment updateAppointment(Long id, Appointment appointment);

    Appointment getAppointmentById(Long id);

    List<Appointment> getUpcomingAppointments();

    List<Appointment> getAllAppointments();

    List<Appointment> getAppointmentsByPatient(Long patientId);

    void deleteAppointment(Long id);

}