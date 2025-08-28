package com.healthcare.service;

import com.healthcare.entity.Patient;

import java.util.List;

public interface PatientService {
    Patient createPatient(Patient patient);

    Patient updatePatient(Long id, Patient patient);

    Patient getPatientById(Long id);

    List<Patient> searchPatientsByName(String name);

    List<Patient> getAllPatients();

    void deletePatient(Long id);
}