package com.example.patientservice.helper;

import com.example.patientservice.dto.PatientRequestDTO;
import com.example.patientservice.dto.PatientResponseDTO;
import com.example.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient) {
        return new PatientResponseDTO(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getDateOfBirth(),
                patient.getRegisteredDate()
        );
    }

    public static Patient toModel(PatientRequestDTO patient) {
        Patient newPatient = new Patient();
        newPatient.setName(patient.getName());
        newPatient.setEmail(patient.getEmail());
        newPatient.setAddress(patient.getAddress());
        newPatient.setDateOfBirth(LocalDate.parse(patient.getDateOfBirth()));
        newPatient.setRegisteredDate(LocalDate.parse(patient.getRegisteredDate()));
        return newPatient;
    }
}
