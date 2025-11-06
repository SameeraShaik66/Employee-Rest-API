package com.example.employee.service;

import com.example.employee.dto.EmployeeRequest;
import org.springframework.http.ResponseEntity;

public interface EmployeeService {



    ResponseEntity<?> create(EmployeeRequest request);
    ResponseEntity<?> getByEmail(String email);
    ResponseEntity<?> getByEmailSpec(String email);
    ResponseEntity<?> getByEmailHql(String email);
    ResponseEntity<?> getByEmailNative(String email);

    ResponseEntity<?> getByName(String name);
    ResponseEntity<?> getByNameSpec(String name);
    ResponseEntity<?> getByNameHql(String name);
    ResponseEntity<?> getByNameNative(String name);

    ResponseEntity<?> updateDetails(String email, EmployeeRequest updates);
    ResponseEntity<?> updatePhone(String email, String phone);
    ResponseEntity<?> deleteByEmail(String email);
}
