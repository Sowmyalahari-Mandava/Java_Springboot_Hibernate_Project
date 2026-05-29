package com.example.hospitalmanagement.repository;

import com.example.hospitalmanagement.entity.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepository
        extends JpaRepository<DoctorSchedule, Long> {

    List<DoctorSchedule> findByDoctorDoctorId(Long doctorId);
}
