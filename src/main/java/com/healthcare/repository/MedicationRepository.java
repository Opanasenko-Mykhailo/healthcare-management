package com.healthcare.repository;

import com.healthcare.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> {
    // Find medications for a given patient
    List<Medication> findByPatientId(Long patientId);

    // Find active medications by date
    List<Medication> findByStartDateBeforeAndEndDateAfter(LocalDate start, LocalDate end);

    // Find medications by name
    List<Medication> findByNameContainingIgnoreCase(String name);
}