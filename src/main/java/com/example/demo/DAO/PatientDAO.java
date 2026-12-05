
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Model.Patient;
import com.example.demo.Repository.PatientRepository;

@Component
public class PatientDAO {

    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return repository.findById(id);
    }

    public Patient updatePatient(Long id, Patient patient) {

        Patient old = repository.findById(id).orElse(null);

        if (old != null) {
            old.setPatientName(patient.getPatientName());
            old.setAge(patient.getAge());
            old.setGender(patient.getGender());
            old.setPhone(patient.getPhone());
            old.setDisease(patient.getDisease());
            old.setAdmissionDate(patient.getAdmissionDate());

            return repository.save(old);
        }

        return null;
    }

    public boolean deletePatient(Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }
}
