package org.example.repository;

import org.example.entity.Customer;

public interface CustomerRepo {
    Customer findById(String customerId);
    void save(Customer cs);
}
