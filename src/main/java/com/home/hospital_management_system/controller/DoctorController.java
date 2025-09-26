package com.home.hospital_management_system.controller;

import com.home.hospital_management_system.Entity.Appointment;
import com.home.hospital_management_system.Entity.Doctor;
import com.home.hospital_management_system.Service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorService.createDoctor(doctor));
    }


    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctor(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, doctor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Appointment Management ----------
    @PostMapping("/{id}/appointments")
    public ResponseEntity<Doctor> addAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        return ResponseEntity.ok(doctorService.addAppointmentToDoctor(id, appointment));
    }

    @DeleteMapping("/{id}/appointments/{appointmentId}")
    public ResponseEntity<Doctor> removeAppointment(@PathVariable Long id, @PathVariable Long appointmentId) {
        return ResponseEntity.ok(doctorService.removeAppointmentFromDoctor(id, appointmentId));
    }
}
