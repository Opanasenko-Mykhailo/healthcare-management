package com.healthcare.service;

import com.healthcare.entity.Medication;

import java.util.List;

public interface MedicationService {
    Medication createMedication(Medication medication);

    Medication updateMedication(Long id, Medication medication);

    Medication getMedicationById(Long id);

    List<Medication> getAllMedications();

    List<Medication> getMedicationsByPatient(Long patientId);

    void deleteMedication(Long id);
}