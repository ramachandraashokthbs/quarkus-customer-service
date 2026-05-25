package com.customerservice.repository;

import com.customerservice.entity.Customer;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CustomerRepository implements PanacheRepository<Customer> {

    public Optional<Customer> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }

    public List<Customer> findAllActive() {
        return find("isActive", true).list();
    }

    public boolean existsByEmail(String email) {
        return find("email", email).count() > 0;
    }

    public boolean existsByEmailExceptId(String email, Long customerId) {
        return find("email = ?1 and id != ?2", email, customerId).count() > 0;
    }

    public List<Customer> findByNameContaining(String name) {
        return find("LOWER(name) like LOWER(?1)", "%" + name + "%").list();
    }

    public long countActive() {
        return find("isActive", true).count();
    }
}