package com.healthcare.service.impl;

import com.healthcare.entity.Appointment;
import com.healthcare.entity.Patient;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AppointmentServiceImplTest {

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientRepository patientRepository;

    private Appointment appointment;
    private Patient patient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        patient = new Patient();
        patient.setId(1L);

        appointment = new Appointment();
        appointment.setId(1L);
        appointment.setPatient(patient);
        appointment.setDoctorName("Dr. Smith");
        appointment.setAppointmentDate(LocalDateTime.now().plusDays(1));
        appointment.setNotes("Checkup");
    }

    @Test
    void createAppointment_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.existsByPatientIdAndAppointmentDate(anyLong(), any()))
                .thenReturn(false);
        when(appointmentRepository.save(appointment)).thenReturn(appointment);

        Appointment created = appointmentService.createAppointment(appointment);
        assertEquals("Dr. Smith", created.getDoctorName());
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void createAppointment_overlapping_throwsException() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.existsByPatientIdAndAppointmentDate(anyLong(), any()))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> appointmentService.createAppointment(appointment));
    }

    @Test
    void getAppointmentById_success() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));
        Appointment found = appointmentService.getAppointmentById(1L);
        assertEquals("Dr. Smith", found.getDoctorName());
    }

    @Test
    void getAllAppointments_success() {
        when(appointmentRepository.findAll()).thenReturn(Arrays.asList(appointment));
        List<Appointment> list = appointmentService.getAllAppointments();
        assertEquals(1, list.size());
    }

    @Test
    void getUpcomingAppointments_success() {
        when(appointmentRepository.findByAppointmentDateAfter(any())).thenReturn(Arrays.asList(appointment));
        List<Appointment> upcoming = appointmentService.getUpcomingAppointments();
        assertEquals(1, upcoming.size());
    }

    @Test
    void deleteAppointment_success() {
        when(appointmentRepository.existsById(1L)).thenReturn(true);
        appointmentService.deleteAppointment(1L);
        verify(appointmentRepository, times(1)).deleteById(1L);
    }
}
