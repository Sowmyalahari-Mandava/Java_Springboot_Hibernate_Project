
package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.Appointment;
import java.util.List;

public interface AppointmentService {

    void bookAppointment(Appointment appointment);

    void updateAppointment(Long id, Appointment appointment);

    void cancelAppointment(Long id);

    Appointment getAppointment(Long id);

    List<Appointment> getAllAppointments();
}
