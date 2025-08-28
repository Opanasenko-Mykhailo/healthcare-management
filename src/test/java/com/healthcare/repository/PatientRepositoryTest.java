package com.healthcare.repository;

import com.healthcare.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    void searchByName_returnsResults() {
        Patient p1 = new Patient();
        p1.setFirstName("Alice");
        p1.setLastName("Smith");
        patientRepository.save(p1);

        List<Patient> result = patientRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase("Alice", "Alice");
        assertEquals(1, result.size());
    }
}
