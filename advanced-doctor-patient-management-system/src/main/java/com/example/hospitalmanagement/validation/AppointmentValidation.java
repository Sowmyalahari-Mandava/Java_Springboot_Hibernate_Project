
package com.example.hospitalmanagement.validation;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Appointment;
import com.example.hospitalmanagement.exception.ValidationException;

public class AppointmentValidation {

    public static void validate(Appointment appointment) {

        if (appointment.getStartTime() == null)
            throw new ValidationException(AppConstants.START_TIME_NULL);

        if (appointment.getEndTime() == null)
            throw new ValidationException(AppConstants.END_TIME_NULL);
    }
}
