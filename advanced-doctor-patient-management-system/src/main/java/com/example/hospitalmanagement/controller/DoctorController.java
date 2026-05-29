
package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.service.DoctorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestBody Doctor doctor) {
        service.saveDoctor(doctor);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable long id, @RequestBody Doctor doctor) {
        service.updateDoctor(id, doctor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        service.deleteDoctor(id);
    }

    @GetMapping("/{id}")
    public Doctor get(@PathVariable long id) {
        return service.getDoctor(id);
    }

    @GetMapping
    public List<Doctor> getAll() {
        return service.getAllDoctors();
    }
}
