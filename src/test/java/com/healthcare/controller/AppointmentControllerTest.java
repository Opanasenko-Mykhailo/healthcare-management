package com.healthcare.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.entity.Appointment;
import com.healthcare.entity.Patient;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    private Patient patient;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        appointmentRepository.deleteAll();
        patientRepository.deleteAll();

        patient = new Patient();
        patient.setFirstName("Alice");
        patient.setLastName("Smith");
        patient = patientRepository.save(patient);

        appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctorName("Dr. Brown");
        appointment.setAppointmentDate(LocalDateTime.now().plusDays(1));
        appointment.setNotes("General Checkup");
    }

    @Test
    void createAppointment_returns201() throws Exception {
        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointment)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.doctorName").value("Dr. Brown"));
    }

    @Test
    void getAppointmentById_returns200() throws Exception {
        Appointment saved = appointmentRepository.save(appointment);
        mockMvc.perform(get("/api/appointments/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.notes").value("General Checkup"));
    }

    @Test
    void getUpcomingAppointments_returns200() throws Exception {
        appointmentRepository.save(appointment);
        mockMvc.perform(get("/api/appointments/upcoming"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void deleteAppointment_returns204() throws Exception {
        Appointment saved = appointmentRepository.save(appointment);
        mockMvc.perform(delete("/api/appointments/{id}", saved.getId()))
                .andExpect(status().isNoContent());
    }
}