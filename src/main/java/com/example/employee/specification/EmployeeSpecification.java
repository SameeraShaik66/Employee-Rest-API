package com.example.employee.specification;

import com.example.employee.entity.Employee;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> emailEquals(String email) {
        return (root, query, cb) -> cb.equal(root.get("email"), email);
    }

    public static Specification<Employee> nameEquals(String name) {
        return (root, query, cb) -> cb.equal(root.get("name"), name);
    }
}
