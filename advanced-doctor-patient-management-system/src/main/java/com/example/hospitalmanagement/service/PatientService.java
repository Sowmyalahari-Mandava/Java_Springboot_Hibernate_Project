
package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.Patient;
import java.util.List;

public interface PatientService {

    void savePatient(Patient patient);

    void updatePatient(Long id, Patient patient);

    void deletePatient(Long id);

    Patient getPatient(Long id);

    List<Patient> getAllPatients();
}
