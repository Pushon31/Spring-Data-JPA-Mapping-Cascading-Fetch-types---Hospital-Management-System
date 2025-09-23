package com.home.hospital_management_system.Service;
import com.home.hospital_management_system.Entity.Appointment;
import com.home.hospital_management_system.Entity.Doctor;
import com.home.hospital_management_system.Repository.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorService {


    private final DoctorRepository doctorRepository;

    // ---------- CRUD Methods ----------
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Transactional(readOnly = true)
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor doctor = getDoctorById(id);
        doctor.setName(updatedDoctor.getName());
        doctor.setEmail(updatedDoctor.getEmail());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        return doctor; // dirty checking auto-save
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    // ---------- Business Methods ----------
    public Doctor addAppointmentToDoctor(Long doctorId, Appointment appointment) {
        Doctor doctor = getDoctorById(doctorId);
        doctor.getAppointments().add(appointment);
        appointment.setDoctor(doctor);
        return doctor;
    }

    public Doctor removeAppointmentFromDoctor(Long doctorId, Long appointmentId) {
        Doctor doctor = getDoctorById(doctorId);
        doctor.getAppointments().removeIf(a -> a.getId().equals(appointmentId));
        return doctor;
    }
}
