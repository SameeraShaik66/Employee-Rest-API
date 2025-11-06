package com.example.employee.repository;

import com.example.employee.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeHqlRepository {

    @PersistenceContext
    private EntityManager em;

    public Employee findByEmailHql(String email) {
        try {
            return em.createQuery("SELECT e FROM Employee e WHERE e.email = :email", Employee.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Employee findByNameHql(String name) {
        try {
            return em.createQuery("SELECT e FROM Employee e WHERE e.name = :name", Employee.class)
                    .setParameter("name", name)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
