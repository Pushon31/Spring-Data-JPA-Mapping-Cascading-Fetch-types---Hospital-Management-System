package com.home.hospital_management_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 60)
    private String name;
    @Column(nullable = false,length = 60)
    private String surname;

    @Column(unique = true,nullable = false,length = 60)
    private String email;

    private String gender;

    @Column(nullable = false,length = 150)
    private String address;

    private LocalDate birthDate;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime registrationDate;

    @Column(nullable = false)
    private String bloodGroup;
    @Column(nullable = false,length = 60)
    private String bloodType;

    private String phoneNumber;

    @OneToOne
    @JoinColumn(name = "patient_insurance_id", nullable = false) //Owning Side
    private Insurance insurance;

    @OneToMany(mappedBy = "patient") //Inverse side

    private List<Appointment> appointment;

}
