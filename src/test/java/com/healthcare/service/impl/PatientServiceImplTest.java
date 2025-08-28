package com.healthcare.service.impl;

import com.healthcare.entity.Patient;
import com.healthcare.repository.PatientRepository;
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

class PatientServiceImplTest {

    @InjectMocks
    private PatientServiceImpl patientService;

    @Mock
    private PatientRepository patientRepository;

    private Patient patient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        patient = new Patient();
        patient.setId(1L);
        patient.setFirstName("John");
        patient.setLastName("Doe");
        patient.setDateOfBirth(LocalDate.of(1990, 1, 1));
        patient.setContactInfo("123456789");
    }

    @Test
    void createPatient_success() {
        when(patientRepository.save(patient)).thenReturn(patient);
        Patient saved = patientService.createPatient(patient);
        assertEquals(patient.getFirstName(), saved.getFirstName());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void createPatient_missingName_throwsException() {
        patient.setFirstName(null);
        assertThrows(IllegalArgumentException.class, () -> patientService.createPatient(patient));
    }

    @Test
    void getPatientById_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        Patient found = patientService.getPatientById(1L);
        assertEquals("John", found.getFirstName());
    }

    @Test
    void getPatientById_notFound_throwsException() {
        when(patientRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> patientService.getPatientById(2L));
    }

    @Test
    void getAllPatients_success() {
        when(patientRepository.findAll()).thenReturn(Arrays.asList(patient));
        List<Patient> list = patientService.getAllPatients();
        assertEquals(1, list.size());
    }

    @Test
    void deletePatient_success() {
        when(patientRepository.existsById(1L)).thenReturn(true);
        patientService.deletePatient(1L);
        verify(patientRepository, times(1)).deleteById(1L);
    }

    @Test
    void deletePatient_notFound_throwsException() {
        when(patientRepository.existsById(2L)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> patientService.deletePatient(2L));
    }

    @Test
    void searchPatientsByName_success() {
        when(patientRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase("John", "John"))
                .thenReturn(Arrays.asList(patient));
        List<Patient> result = patientService.searchPatientsByName("John");
        assertEquals(1, result.size());
    }
}
