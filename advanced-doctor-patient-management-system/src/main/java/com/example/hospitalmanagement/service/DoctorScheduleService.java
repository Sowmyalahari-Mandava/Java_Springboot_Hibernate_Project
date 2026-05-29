package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.DoctorSchedule;

import java.util.List;

public interface DoctorScheduleService {

    void addSchedule(DoctorSchedule schedule);

    void updateSchedule(Long id, DoctorSchedule schedule);

    void deleteSchedule(Long id);

    DoctorSchedule getSchedule(Long id);

    List<DoctorSchedule> getAllSchedules();

    List<DoctorSchedule> getDoctorAvailability(Long doctorId);
}
