package com.home.hospital_management_system.Service;

import com.home.hospital_management_system.Repository.InsuranceRepository;
import com.home.hospital_management_system.Repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;


}
