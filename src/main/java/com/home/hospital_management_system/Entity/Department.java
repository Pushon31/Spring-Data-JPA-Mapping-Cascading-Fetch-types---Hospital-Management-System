package com.home.hospital_management_system.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String name;

    @OneToOne
    private Doctor headDoctor; //Owning side

    @ManyToMany
    @JoinTable(name = "Department_Doctors",
    joinColumns = @JoinColumn(name = "dept_id"),
    inverseJoinColumns = @JoinColumn (name = "docter_id"))

    private Set<Doctor> doctors = new HashSet<>();

}
