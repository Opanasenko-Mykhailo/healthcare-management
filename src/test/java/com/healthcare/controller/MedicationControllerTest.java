package com.healthcare.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.entity.Medication;
import com.healthcare.entity.Patient;
import com.healthcare.repository.MedicationRepository;
import com.healthcare.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MedicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MedicationRepository medicationRepository;

    @Autowired
    private PatientRepository patientRepository;

    private Patient patient;
    private Medication medication;

    @BeforeEach
    void setUp() {
        medicationRepository.deleteAll();
        patientRepository.deleteAll();

        patient = new Patient();
        patient.setFirstName("Bob");
        patient.setLastName("Taylor");
        patient = patientRepository.save(patient);

        medication = new Medication();
        medication.setPatient(patient);
        medication.setName("Paracetamol");
        medication.setDosage("500mg");
        medication.setStartDate(LocalDate.now());
        medication.setEndDate(LocalDate.now().plusDays(7));
    }

    @Test
    void createMedication_returns201() throws Exception {
        mockMvc.perform(post("/api/medications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(medication)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Paracetamol"));
    }

    @Test
    void getMedicationsByPatient_returns200() throws Exception {
        medicationRepository.save(medication);
        mockMvc.perform(get("/api/medications/patient/{patientId}", patient.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void deleteMedication_returns204() throws Exception {
        Medication saved = medicationRepository.save(medication);
        mockMvc.perform(delete("/api/medications/{id}", saved.getId()))
                .andExpect(status().isNoContent());
    }
}