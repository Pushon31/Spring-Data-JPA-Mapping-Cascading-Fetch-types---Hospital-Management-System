package com.home.hospital_management_system.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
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

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Appointment> appointments = new ArrayList<>(); //inverse side
    @ManyToMany(mappedBy = "doctors")
    @JsonIgnore
    private Set<Department> departments = new HashSet<>();


}
