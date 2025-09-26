package com.home.hospital_management_system.controller;

import com.home.hospital_management_system.Entity.Appointment;
import com.home.hospital_management_system.Entity.Patient;
import com.home.hospital_management_system.Service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.createPatient(patient));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.updatePatient(id, patient));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Insurance & Appointment ----------
    @PutMapping("/{id}/insurance/disassociate")
    public ResponseEntity<Patient> disassociateInsurance(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.disassociateInsurance(id));
    }

    @PostMapping("/{id}/appointments")
    public ResponseEntity<Patient> addAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        return ResponseEntity.ok(patientService.addAppointmentToPatient(id, appointment));
    }

    @DeleteMapping("/{id}/appointments/{appointmentId}")
    public ResponseEntity<Patient> removeAppointment(@PathVariable Long id, @PathVariable Long appointmentId) {
        return ResponseEntity.ok(patientService.removeAppointmentFromPatient(id, appointmentId));
    }
}

