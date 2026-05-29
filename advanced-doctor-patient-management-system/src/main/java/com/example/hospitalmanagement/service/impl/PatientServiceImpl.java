
package com.example.hospitalmanagement.service.impl;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.exception.PatientNotFoundException;
import com.example.hospitalmanagement.repository.PatientRepository;
import com.example.hospitalmanagement.service.PatientService;
import com.example.hospitalmanagement.validation.PatientValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;

    public PatientServiceImpl(PatientRepository repository) {
        this.repository = repository;
    }

    public void savePatient(Patient patient) {
        PatientValidation.validate(patient);
        repository.save(patient);
    }

    public void updatePatient(Long id, Patient patient) {
        Patient existing = getPatient(id);
        existing.setPatientName(patient.getPatientName());
        existing.setReasonForVisit(patient.getReasonForVisit());
        repository.save(existing);
    }

    public void deletePatient(Long id) {
        repository.deleteById(id);
    }

    public Patient getPatient(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(AppConstants.PATIENT_NOT_FOUND));
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }
}
