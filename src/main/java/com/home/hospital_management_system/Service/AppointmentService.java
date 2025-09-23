package com.home.hospital_management_system.Service;

import com.home.hospital_management_system.Entity.Appointment;
import com.home.hospital_management_system.Entity.Doctor;
import com.home.hospital_management_system.Entity.Patient;
import com.home.hospital_management_system.Repository.AppointmentRepository;
import com.home.hospital_management_system.Repository.DoctorRepository;
import com.home.hospital_management_system.Repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment addAppointment(Appointment appointment,Long doctorId,Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if (appointment.getId() != null)throw new IllegalStateException("appointment already exists");

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //this will automatically call the update bcz it is dirty now

        doctor.getAppointments().add(appointment); //just for bidirectional consistency

        return appointment;
    }


}
