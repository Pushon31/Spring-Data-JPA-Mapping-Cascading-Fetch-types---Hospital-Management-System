package com.home.hospital_management_system.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;
    @Column(length = 100)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "patient_id",nullable = false) //Owning Side
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "doctor_id",nullable = false) //Owning Side
    private Doctor doctor;

}
