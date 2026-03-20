package com.practice.EmployeeManagementSystem.service;

import com.practice.EmployeeManagementSystem.exception.ResourceNotFoundException;
import com.practice.EmployeeManagementSystem.model.Employee;
import com.practice.EmployeeManagementSystem.model.dto.EmployeeRequest;
import com.practice.EmployeeManagementSystem.model.dto.EmployeeResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {              // ← no @Service here
    List<EmployeeResponse> getAllEmployees();
    EmployeeResponse getEmployeeById(Long id) throws ResourceNotFoundException;
    EmployeeResponse createEmployee(EmployeeRequest request);
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    void deleteEmployee(Long id);
}