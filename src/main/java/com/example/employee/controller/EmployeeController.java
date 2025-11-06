package com.example.employee.controller;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.PhoneRequest;
import com.example.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Validated
public class EmployeeController {

    private final EmployeeService service;
    

    // Create (Name + Email required; phone optional)
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody EmployeeRequest req) {
        return service.create(req);
    }

    // Read by email (repo)
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    // Read by email using Specification
    @GetMapping("/email/spec/{email}")
    public ResponseEntity<?> getByEmailSpec(@PathVariable String email) {
        return service.getByEmailSpec(email);
    }

    // Read by email using HQL
    @GetMapping("/email/hql/{email}")
    public ResponseEntity<?> getByEmailHql(@PathVariable String email) {
        return service.getByEmailHql(email);
    }

    // Read by email using native
    @GetMapping("/email/native/{email}")
    public ResponseEntity<?> getByEmailNative(@PathVariable String email) {
        return service.getByEmailNative(email);
    }

    // Read by name (repo)
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        return service.getByName(name);
    }

    // Read by name using spec/hql/native
    @GetMapping("/name/spec/{name}")
    public ResponseEntity<?> getByNameSpec(@PathVariable String name) {
        return service.getByNameSpec(name);
    }

    @GetMapping("/name/hql/{name}")
    public ResponseEntity<?> getByNameHql(@PathVariable String name) {
        return service.getByNameHql(name);
    }

    @GetMapping("/name/native/{name}")
    public ResponseEntity<?> getByNameNative(@PathVariable String name) {
        return service.getByNameNative(name);
    }

    // Update details (lastName, phone, address) by email
    @PutMapping("/details/{email}")
    public ResponseEntity<?> updateDetails(@PathVariable String email, @RequestBody EmployeeRequest updates) {
        return service.updateDetails(email, updates);
    }

    // Update phone only (use PhoneRequest)
    @PatchMapping("/phone/{email}")
    public ResponseEntity<?> updatePhone(@PathVariable String email, @Valid @RequestBody PhoneRequest phoneRequest) {
        return service.updatePhone(email, phoneRequest.getPhone());
    }

    // Delete by email
    @DeleteMapping("/{email}")
    public ResponseEntity<?> deleteByEmail(@PathVariable String email) {
        return service.deleteByEmail(email);
    }
}
