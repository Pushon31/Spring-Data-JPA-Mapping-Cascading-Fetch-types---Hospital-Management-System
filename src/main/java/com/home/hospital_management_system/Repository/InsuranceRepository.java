package com.home.hospital_management_system.Repository;

import com.home.hospital_management_system.Entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface InsuranceRepository extends JpaRepository<Insurance, Integer> {
}