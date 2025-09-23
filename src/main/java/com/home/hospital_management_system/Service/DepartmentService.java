package com.home.hospital_management_system.Service;

import com.home.hospital_management_system.Entity.Department;
import com.home.hospital_management_system.Entity.Doctor;
import com.home.hospital_management_system.Repository.DepartmentRepository;
import com.home.hospital_management_system.Repository.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;

    // ---------- Basic CRUD ----------
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department updateDepartment(Long id, Department updated) {
        Department dept = getDepartmentById(id);
        dept.setName(updated.getName());
        // headDoctor বা doctors সেট করার আলাদা মেথড আছে
        return dept;   // dirty checking auto-save
    }

    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    // ---------- Business Methods ----------
    /** নতুন হেড ডাক্তার অ্যাসাইন করা */
    public Department assignHeadDoctor(Long deptId, Long doctorId) {
        Department dept = getDepartmentById(deptId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));
        dept.setHeadDoctor(doctor);
        return dept;
    }

    /** ডিপার্টমেন্টে ডাক্তার যোগ করা */
    public Department addDoctorToDepartment(Long deptId, Long doctorId) {
        Department dept = getDepartmentById(deptId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));
        dept.getDoctors().add(doctor);
        // bidirectional চাইলে: doctor.getDepartments().add(dept);
        return dept;
    }

    /** ডিপার্টমেন্ট থেকে ডাক্তার রিমুভ করা */
    public Department removeDoctorFromDepartment(Long deptId, Long doctorId) {
        Department dept = getDepartmentById(deptId);
        dept.getDoctors().removeIf(d -> d.getId().equals(doctorId));
        // bidirectional চাইলে: doctor.getDepartments().remove(dept);
        return dept;
    }
}
