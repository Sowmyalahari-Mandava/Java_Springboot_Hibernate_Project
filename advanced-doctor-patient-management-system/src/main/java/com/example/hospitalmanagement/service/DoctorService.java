
package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.Doctor;
import java.util.List;

public interface DoctorService {

    void saveDoctor(Doctor doctor);

    void updateDoctor(Long id, Doctor doctor);

    void deleteDoctor(Long id);

    Doctor getDoctor(Long id);

    List<Doctor> getAllDoctors();
}
