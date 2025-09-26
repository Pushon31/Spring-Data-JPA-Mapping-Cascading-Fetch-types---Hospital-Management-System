package com.home.hospital_management_system.controller;

import com.home.hospital_management_system.Entity.Department;
import com.home.hospital_management_system.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> createDepartment(@RequestBody Department dept) {
        return ResponseEntity.ok(departmentService.createDepartment(dept));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody Department dept) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, dept));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Business ----------
    @PutMapping("/{deptId}/headDoctor/{doctorId}")
    public ResponseEntity<Department> assignHeadDoctor(@PathVariable Long deptId, @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.assignHeadDoctor(deptId, doctorId));
    }

    @PostMapping("/{deptId}/doctors/{doctorId}")
    public ResponseEntity<Department> addDoctor(@PathVariable Long deptId, @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.addDoctorToDepartment(deptId, doctorId));
    }

    @DeleteMapping("/{deptId}/doctors/{doctorId}")
    public ResponseEntity<Department> removeDoctor(@PathVariable Long deptId, @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.removeDoctorFromDepartment(deptId, doctorId));
    }
}
