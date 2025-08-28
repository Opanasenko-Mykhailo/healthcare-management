package com.healthcare.service;

import com.healthcare.entity.Medication;
import com.healthcare.entity.Patient;
import com.healthcare.repository.MedicationRepository;
import com.healthcare.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {

    private final MedicationRepository medicationRepository;
    private final PatientRepository patientRepository;

    @Override
    public Medication createMedication(Medication medication) {
        if (medication.getName() == null || medication.getDosage() == null) {
            throw new IllegalArgumentException("Medication name and dosage are required");
        }

        Patient patient = patientRepository.findById(medication.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found with id: "
                        + medication.getPatient().getId()));
        medication.setPatient(patient);

        return medicationRepository.save(medication);
    }

    @Override
    public Medication updateMedication(Long id, Medication updated) {
        Medication medication = medicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medication not found with id: " + id));

        medication.setName(updated.getName());
        medication.setDosage(updated.getDosage());
        medication.setStartDate(updated.getStartDate());
        medication.setEndDate(updated.getEndDate());

        if (updated.getPatient() != null) {
            Patient patient = patientRepository.findById(updated.getPatient().getId())
                    .orElseThrow(() -> new RuntimeException("Patient not found with id: "
                            + updated.getPatient().getId()));
            medication.setPatient(patient);
        }

        return medicationRepository.save(medication);
    }

    @Override
    public Medication getMedicationById(Long id) {
        return medicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medication not found with id: " + id));
    }

    @Override
    public List<Medication> getAllMedications() {
        return medicationRepository.findAll();
    }

    @Override
    public List<Medication> getMedicationsByPatient(Long patientId) {
        return medicationRepository.findByPatientId(patientId);
    }

    @Override
    public void deleteMedication(Long id) {
        if (!medicationRepository.existsById(id)) {
            throw new RuntimeException("Medication not found with id: " + id);
        }
        medicationRepository.deleteById(id);
    }
}