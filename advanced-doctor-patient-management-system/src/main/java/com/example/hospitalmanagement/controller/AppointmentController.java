
package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.entity.Appointment;
import com.example.hospitalmanagement.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestBody Appointment appointment) {
        service.bookAppointment(appointment);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody Appointment appointment) {
        service.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.cancelAppointment(id);
    }

    @GetMapping("/{id}")
    public Appointment get(@PathVariable Long id) {
        return service.getAppointment(id);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }
}
