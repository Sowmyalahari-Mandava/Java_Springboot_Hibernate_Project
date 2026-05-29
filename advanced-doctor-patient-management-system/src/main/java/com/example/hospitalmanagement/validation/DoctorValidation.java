
package com.example.hospitalmanagement.validation;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.exception.ValidationException;

public class DoctorValidation {

    public static void validate(Doctor doctor) {

        if (doctor.getDoctorName() == null || doctor.getDoctorName().isBlank())
            throw new ValidationException(AppConstants.DOCTOR_NAME_NULL);

        if (doctor.getSpecialization() == null || doctor.getSpecialization().isBlank())
            throw new ValidationException(AppConstants.SPECIALIZATION_NULL);
    }
}
