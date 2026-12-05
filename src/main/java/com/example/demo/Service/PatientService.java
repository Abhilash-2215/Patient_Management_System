
package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.Patient;

@Service
public class PatientService {

    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao = dao;
    }

    public Patient savePatient(Patient patient) {
        return dao.savePatient(patient);
    }

    public List<Patient> getAllPatients() {
        return dao.getAllPatients();
    }

    public Optional<Patient> getPatientById(Long id) {
        return dao.getPatientById(id);
    }

    public Patient updatePatient(Long id, Patient patient) {
        return dao.updatePatient(id, patient);
    }

    public boolean deletePatient(Long id) {
        return dao.deletePatient(id);
    }
}
