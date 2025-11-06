package com.example.employee.repository;

import com.example.employee.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeNativeRepository {

    @PersistenceContext
    private EntityManager em;

    public Employee findByEmailNative(String email) {
        try {
            return (Employee) em.createNativeQuery("SELECT * FROM employee WHERE email = :email", Employee.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Employee findByNameNative(String name) {
        try {
            return (Employee) em.createNativeQuery("SELECT * FROM employee WHERE name = :name", Employee.class)
                    .setParameter("name", name)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
