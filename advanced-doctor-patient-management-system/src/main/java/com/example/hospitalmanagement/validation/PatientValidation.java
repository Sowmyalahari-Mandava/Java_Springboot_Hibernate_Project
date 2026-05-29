
package com.example.hospitalmanagement.validation;

import com.example.hospitalmanagement.constants.AppConstants;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.exception.ValidationException;

public class PatientValidation {

    public static void validate(Patient patient) {

        if (patient.getPatientName() == null || patient.getPatientName().isBlank())
            throw new ValidationException(AppConstants.PATIENT_NAME_NULL);

        if (patient.getReasonForVisit() == null || patient.getReasonForVisit().isBlank())
            throw new ValidationException(AppConstants.REASON_NULL);
    }
}
