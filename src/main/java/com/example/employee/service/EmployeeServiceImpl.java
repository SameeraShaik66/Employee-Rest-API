package com.example.employee.service;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeHqlRepository;
import com.example.employee.repository.EmployeeNativeRepository;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.specification.EmployeeSpecification;
import jakarta.persistence.NoResultException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;
    private final EmployeeHqlRepository hqlRepo;
    private final EmployeeNativeRepository nativeRepo;

    @Override
    @Transactional
    public ResponseEntity<?> create(EmployeeRequest req) {
        if (req == null) return ResponseEntity.badRequest().body("Request body required");
        if (req.getName() == null || req.getName().isBlank()) return ResponseEntity.badRequest().body("Name is required");
        if (req.getEmail() == null || req.getEmail().isBlank()) return ResponseEntity.badRequest().body("Email is required");

        Employee existing = repo.findByEmail(req.getEmail());
        if (existing != null) return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");

        Employee e = new Employee();
        e.setName(req.getName());
        e.setEmail(req.getEmail());
        e.setLastName(req.getLastName());
        e.setPhone(req.getPhone());
        e.setAddress(req.getAddress());

        try {
            Employee saved = repo.save(e);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists (constraint)");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create: " + ex.getMessage());
        }
    }

    @Override
    public ResponseEntity<?> getByEmail(String email) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        Employee e = repo.findByEmail(email);
        return e == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found") : ResponseEntity.ok(e);
    }

@Override
public ResponseEntity<?> getByEmailSpec(String email) {

    if (email == null || email.isBlank()) {
        return ResponseEntity.badRequest().body("Email is required");
    }

    Specification<Employee> spec = EmployeeSpecification.emailEquals(email);

    Optional<Employee> opt = repo.findOne(spec); // Make sure return type is Optional

    if (opt.isPresent()) {
        return ResponseEntity.ok(opt.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found (spec)");
    }
}

    @Override
    public ResponseEntity<?> getByEmailHql(String email) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        try {
            Employee e = hqlRepo.findByEmailHql(email);
            return e == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found (hql)") : ResponseEntity.ok(e);
        } catch (NoResultException nre) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found (hql)");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error (hql): " + ex.getMessage());
        }
    }

    @Override
    public ResponseEntity<?> getByEmailNative(String email) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        try {
            Employee e = nativeRepo.findByEmailNative(email);
            return e == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found (native)") : ResponseEntity.ok(e);
        } catch (NoResultException nre) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found (native)");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error (native): " + ex.getMessage());
        }
    }

    // NAME variants (repo/spec/hql/native)
  @Override
public ResponseEntity<?> getByName(String name) {

    if (name == null || name.isBlank()) {
        return ResponseEntity.badRequest().body("Name is required");
    }

    Optional<Employee> opt = repo.findByName(name);

    if (opt.isPresent()) {
        return ResponseEntity.ok(opt.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Name not found");
    }
}

   @Override
public ResponseEntity<?> getByNameSpec(String name) {

    if (name == null || name.isBlank()) {
        return ResponseEntity.badRequest().body("Name is required");
    }

    Specification<Employee> spec = EmployeeSpecification.nameEquals(name);

    Optional<Employee> opt = repo.findOne(spec);

    if (opt.isPresent()) {
        return ResponseEntity.ok(opt.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Name not found (spec)");
    }
}

    @Override
    public ResponseEntity<?> getByNameHql(String name) {
        if (name == null || name.isBlank()) return ResponseEntity.badRequest().body("Name required");
        Employee e = hqlRepo.findByNameHql(name);
        return e == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Name not found (hql)") : ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<?> getByNameNative(String name) {
        if (name == null || name.isBlank()) return ResponseEntity.badRequest().body("Name required");
        Employee e = nativeRepo.findByNameNative(name);
        return e == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Name not found (native)") : ResponseEntity.ok(e);
    }

    @Override
    @Transactional
    public ResponseEntity<?> updateDetails(String email, EmployeeRequest updates) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        Employee existing = repo.findByEmail(email);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        // update optional fields (only the fields present in request)
        if (updates.getLastName() != null) existing.setLastName(updates.getLastName());
        if (updates.getPhone() != null) existing.setPhone(updates.getPhone());
        if (updates.getAddress() != null) existing.setAddress(updates.getAddress());
        Employee saved = repo.save(existing);
        return ResponseEntity.ok(saved);
    }

    @Override
    @Transactional
    public ResponseEntity<?> updatePhone(String email, String phone) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        if (phone == null || phone.isBlank()) return ResponseEntity.badRequest().body("Phone required");
        Employee existing = repo.findByEmail(email);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        existing.setPhone(phone);
        repo.save(existing);
        return ResponseEntity.ok("Phone updated");
    }

    @Override
    @Transactional
    public ResponseEntity<?> deleteByEmail(String email) {
        if (email == null || email.isBlank()) return ResponseEntity.badRequest().body("Email required");
        Employee existing = repo.findByEmail(email);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        repo.delete(existing);
        return ResponseEntity.ok("Employee deleted");
    }
}