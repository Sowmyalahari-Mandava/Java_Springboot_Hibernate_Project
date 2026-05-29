
package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestBody Patient patient) {
        service.savePatient(patient);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody Patient patient) {
        service.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deletePatient(id);
    }

    @GetMapping("/{id}")
    public Patient get(@PathVariable Long id) {
        return service.getPatient(id);
    }

    @GetMapping
    public List<Patient> getAll() {
        return service.getAllPatients();
    }
}
