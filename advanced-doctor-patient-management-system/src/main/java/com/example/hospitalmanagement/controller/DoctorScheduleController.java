package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.entity.DoctorSchedule;
import com.example.hospitalmanagement.service.DoctorScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class DoctorScheduleController {

    private final DoctorScheduleService service;

    public DoctorScheduleController(
            DoctorScheduleService service) {

        this.service = service;
    }

    @PostMapping
    public void create(
            @RequestBody DoctorSchedule schedule) {

        service.addSchedule(schedule);
    }

    @PutMapping("/{id}")
    public void update(
            @PathVariable Long id,
            @RequestBody DoctorSchedule schedule) {

        service.updateSchedule(id, schedule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.deleteSchedule(id);
    }

    @GetMapping("/{id}")
    public DoctorSchedule get(@PathVariable Long id) {

        return service.getSchedule(id);
    }

    @GetMapping
    public List<DoctorSchedule> getAll() {

        return service.getAllSchedules();
    }

    @GetMapping("/doctor/{doctorId}")
    public List<DoctorSchedule> getDoctorAvailability(
            @PathVariable Long doctorId) {

        return service.getDoctorAvailability(doctorId);
    }
}
