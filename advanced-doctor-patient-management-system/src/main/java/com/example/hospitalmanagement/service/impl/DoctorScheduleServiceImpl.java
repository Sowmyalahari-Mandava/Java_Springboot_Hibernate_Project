package com.example.hospitalmanagement.service.impl;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.entity.DoctorSchedule;
import com.example.hospitalmanagement.exception.ScheduleNotFoundException;
import com.example.hospitalmanagement.repository.DoctorRepository;
import com.example.hospitalmanagement.repository.DoctorScheduleRepository;
import com.example.hospitalmanagement.service.DoctorScheduleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorScheduleServiceImpl
        implements DoctorScheduleService {

    private final DoctorScheduleRepository repository;

    private final DoctorRepository doctorRepository;

    public DoctorScheduleServiceImpl(
            DoctorScheduleRepository repository,
            DoctorRepository doctorRepository) {

        this.repository = repository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public void addSchedule(DoctorSchedule schedule) {

        Long doctorId =
                schedule.getDoctor().getDoctorId();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ScheduleNotFoundException(
                                "Doctor not found"));

        schedule.setDoctor(doctor);

        repository.save(schedule);
    }

    @Override
    public void updateSchedule(Long id,
                               DoctorSchedule schedule) {

        DoctorSchedule existing = getSchedule(id);

        existing.setScheduleDate(schedule.getScheduleDate());

        existing.setStartTime(schedule.getStartTime());

        existing.setEndTime(schedule.getEndTime());

        existing.setAvailability(schedule.getAvailability());

        repository.save(existing);
    }

    @Override
    public void deleteSchedule(Long id) {

        repository.deleteById(id);
    }

    @Override
    public DoctorSchedule getSchedule(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ScheduleNotFoundException(
                                AppConstants.SCHEDULE_NOT_FOUND));
    }

    @Override
    public List<DoctorSchedule> getAllSchedules() {

        return repository.findAll();
    }

    @Override
    public List<DoctorSchedule> getDoctorAvailability(
            Long doctorId) {

        List<DoctorSchedule> schedules =
                repository.findByDoctorDoctorId(doctorId);

        if (schedules.isEmpty()) {

            throw new ScheduleNotFoundException(
                    "No schedules found for doctor id : "
                            + doctorId);
        }

        return schedules;
    }
}
