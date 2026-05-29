package com.example.hospitalmanagement.service.impl;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Appointment;
import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.entity.DoctorSchedule;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.enums.AvailabilityStatus;
import com.example.hospitalmanagement.exception.AppointmentNotFoundException;
import com.example.hospitalmanagement.exception.SlotUnavailableException;
import com.example.hospitalmanagement.repository.AppointmentRepository;
import com.example.hospitalmanagement.repository.DoctorRepository;
import com.example.hospitalmanagement.repository.DoctorScheduleRepository;
import com.example.hospitalmanagement.repository.PatientRepository;
import com.example.hospitalmanagement.service.AppointmentService;
import com.example.hospitalmanagement.validation.AppointmentValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl
        implements AppointmentService {

    private final AppointmentRepository repository;

    private final DoctorScheduleRepository scheduleRepository;

    private final DoctorRepository doctorRepository;

    private final PatientRepository patientRepository;

    public AppointmentServiceImpl(
            AppointmentRepository repository,
            DoctorScheduleRepository scheduleRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {

        this.repository = repository;
        this.scheduleRepository = scheduleRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public void bookAppointment(Appointment appointment) {

        AppointmentValidation.validate(appointment);

        Long doctorId =
                appointment.getDoctor().getDoctorId();

        Long patientId =
                appointment.getPatient().getPatientId();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new SlotUnavailableException(
                                "Doctor not found"));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new SlotUnavailableException(
                                "Patient not found"));

        List<DoctorSchedule> schedules =
                scheduleRepository.findByDoctorDoctorId(
                        doctorId);

        boolean available = schedules.stream()
                .anyMatch(schedule ->

                        schedule.getAvailability()
                                == AvailabilityStatus.AVAILABLE

                                &&

                                appointment.getStartTime()
                                        .toLocalTime()
                                        .compareTo(
                                                schedule.getStartTime()) >= 0

                                &&

                                appointment.getEndTime()
                                        .toLocalTime()
                                        .compareTo(
                                                schedule.getEndTime()) <= 0
                );

        if (!available) {

            throw new SlotUnavailableException(
                    AppConstants.SLOT_NOT_AVAILABLE);
        }

        appointment.setDoctor(doctor);

        appointment.setPatient(patient);

        repository.save(appointment);
    }

    @Override
    public void updateAppointment(
            Long id,
            Appointment appointment) {

        Appointment existing = getAppointment(id);

        existing.setStartTime(
                appointment.getStartTime());

        existing.setEndTime(
                appointment.getEndTime());

        repository.save(existing);
    }

    @Override
    public void cancelAppointment(Long id) {

        repository.deleteById(id);
    }

    @Override
    public Appointment getAppointment(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new AppointmentNotFoundException(
                                AppConstants.APPOINTMENT_NOT_FOUND));
    }

    @Override
    public List<Appointment> getAllAppointments() {

        return repository.findAll();
    }
}
