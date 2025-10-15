package org.example.loyalty.loyalty.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findByIdIn(List<Integer> customerIds);
}
