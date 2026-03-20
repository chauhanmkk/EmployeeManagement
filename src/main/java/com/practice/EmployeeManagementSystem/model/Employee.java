package com.practice.EmployeeManagementSystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employees")   // ← explicit table name, good practice
@Getter @Setter
@Builder                     // ← needed for DTO mapping
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)  // ← email should be unique
    private String email;

    private String department;
    private int salary;
    private boolean isActive;
}
