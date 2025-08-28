package com.healthcare.service.impl;

import com.healthcare.entity.Medication;
import com.healthcare.entity.Patient;
import com.healthcare.repository.MedicationRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.MedicationServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MedicationServiceImplTest {

    @InjectMocks
    private MedicationServiceImpl medicationService;

    @Mock
    private MedicationRepository medicationRepository;

    @Mock
    private PatientRepository patientRepository;

    private Medication medication;
    private Patient patient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        patient = new Patient();
        patient.setId(1L);

        medication = new Medication();
        medication.setId(1L);
        medication.setPatient(patient);
        medication.setName("Aspirin");
        medication.setDosage("100mg");
        medication.setStartDate(LocalDate.now());
        medication.setEndDate(LocalDate.now().plusDays(5));
    }

    @Test
    void createMedication_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(medicationRepository.save(medication)).thenReturn(medication);

        Medication created = medicationService.createMedication(medication);
        assertEquals("Aspirin", created.getName());
    }

    @Test
    void createMedication_missingName_throwsException() {
        medication.setName(null);
        assertThrows(IllegalArgumentException.class, () -> medicationService.createMedication(medication));
    }

    @Test
    void getMedicationsByPatient_success() {
        when(medicationRepository.findByPatientId(1L)).thenReturn(Arrays.asList(medication));
        List<Medication> meds = medicationService.getMedicationsByPatient(1L);
        assertEquals(1, meds.size());
    }

    @Test
    void deleteMedication_success() {
        when(medicationRepository.existsById(1L)).thenReturn(true);
        medicationService.deleteMedication(1L);
        verify(medicationRepository, times(1)).deleteById(1L);
    }
}