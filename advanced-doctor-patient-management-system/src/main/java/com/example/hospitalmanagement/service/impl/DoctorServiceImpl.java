
package com.example.hospitalmanagement.service.impl;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.exception.DoctorNotFoundException;
import com.example.hospitalmanagement.repository.DoctorRepository;
import com.example.hospitalmanagement.service.DoctorService;
import com.example.hospitalmanagement.validation.DoctorValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository;

    public DoctorServiceImpl(DoctorRepository repository) {
        this.repository = repository;
    }

    public void saveDoctor(Doctor doctor) {
        DoctorValidation.validate(doctor);
        repository.save(doctor);
    }

    public void updateDoctor(Long id, Doctor doctor) {
        Doctor existing = getDoctor(id);
        existing.setDoctorName(doctor.getDoctorName());
        existing.setSpecialization(doctor.getSpecialization());
        repository.save(existing);
    }

    public void deleteDoctor(Long id) {
        repository.deleteById(id);
    }

    public Doctor getDoctor(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(AppConstants.DOCTOR_NOT_FOUND));
    }

    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }
}
