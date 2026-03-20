package com.practice.EmployeeManagementSystem.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.*;

@Getter
@Builder                    // ← needed to build response from entity
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    private Long id;        // ← always include id in response
    private String name;
    private String email;
    private String department;
    private int salary;
    private boolean isActive;
}