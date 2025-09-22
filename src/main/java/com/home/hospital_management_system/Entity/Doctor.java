package com.home.hospital_management_system.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @Column(nullable = false)
   private String name;
   @Column(unique = true,nullable = false)
    private String email;

   @Column(length = 200)
   private String specialization;

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments; //inverse side
    @ManyToMany(mappedBy = "doctors")
    private Set<Department> departments = new HashSet<>();


}
