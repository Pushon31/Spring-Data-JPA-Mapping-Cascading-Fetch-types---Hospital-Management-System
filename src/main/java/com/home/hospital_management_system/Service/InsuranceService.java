package com.home.hospital_management_system.Service;

import com.home.hospital_management_system.Entity.Insurance;
import com.home.hospital_management_system.Entity.Patient;
import com.home.hospital_management_system.Repository.InsuranceRepository;
import com.home.hospital_management_system.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient =patientRepository.findById((patientId)).orElseThrow(()->new EntityNotFoundException("Patient not found with id : "+ patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); //This is for bidirectional consistency maintain (optional)

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient= patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Patient not found with id : "+ patientId));
        patient.setInsurance(null);
        return patient;
    }

}
