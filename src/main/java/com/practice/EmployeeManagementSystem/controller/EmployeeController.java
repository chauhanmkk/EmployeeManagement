package com.practice.EmployeeManagementSystem.controller;

import com.practice.EmployeeManagementSystem.model.dto.EmployeeRequest;
import com.practice.EmployeeManagementSystem.model.dto.EmployeeResponse;
import com.practice.EmployeeManagementSystem.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        return new ResponseEntity<>(employeeService.getAllEmployees(), HttpStatus.OK);
    }

    @GetMapping("/search")
    ResponseEntity<EmployeeResponse> getEmployeeById(@RequestParam("id") Long id) {
        return new ResponseEntity<>(employeeService.getEmployeeById(id), HttpStatus.OK);
    }

    @PostMapping
    ResponseEntity<EmployeeResponse> postEmployee(@Valid  @RequestBody EmployeeRequest employee) {
        return new ResponseEntity<>(employeeService.createEmployee(employee), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<String> deleteById(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/{id}")
    ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
                                                    @Valid @RequestBody EmployeeRequest request) {
        return new ResponseEntity<>(employeeService.updateEmployee(id, request), HttpStatus.OK);
    }
}
