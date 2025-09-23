package com.home.hospital_management_system.Service;

import com.home.hospital_management_system.Entity.Appointment;
import com.home.hospital_management_system.Entity.Patient;
import com.home.hospital_management_system.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;

    // ---------- CRUD Methods ----------
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Transactional(readOnly = true)
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient patient = getPatientById(id);
        patient.setName(updatedPatient.getName());

        patient.setEmail(updatedPatient.getEmail());
        patient.setGender(updatedPatient.getGender());
        patient.setAddress(updatedPatient.getAddress());
        patient.setBirthDate(updatedPatient.getBirthDate());
        patient.setBloodGroup(updatedPatient.getBloodGroup());
        patient.setBloodType(updatedPatient.getBloodType());
        patient.setPhoneNumber(updatedPatient.getPhoneNumber());
        return patient; // dirty checking auto-save
    }

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    // ---------- Business Methods ----------
    public Patient disassociateInsurance(Long patientId) {
        Patient patient = getPatientById(patientId);
        patient.setInsurance(null); // orphanRemoval auto-update
        return patient;
    }

    public Patient addAppointmentToPatient(Long patientId, Appointment appointment) {
        Patient patient = getPatientById(patientId);
        patient.getAppointments().add(appointment);
        appointment.setPatient(patient);
        return patient;
    }

    public Patient removeAppointmentFromPatient(Long patientId, Long appointmentId) {
        Patient patient = getPatientById(patientId);
        patient.getAppointments().removeIf(a -> a.getId().equals(appointmentId));
        return patient;
    }
}