package com.home.hospital_management_system.Repository;

import com.home.hospital_management_system.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}