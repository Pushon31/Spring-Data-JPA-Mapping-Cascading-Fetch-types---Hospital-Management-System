package com.home.hospital_management_system.Repository;

import com.home.hospital_management_system.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
