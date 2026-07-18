package org.example.repository;

import java.util.HashMap;
import java.util.Map;
import org.example.entity.Customer;

public class InMemoryCustomerRepo implements CustomerRepo{
    private Map<String,Customer> customerMap;
    public InMemoryCustomerRepo(){
        customerMap = new HashMap<>();
    }
    @Override
    public Customer findById(String customerId) {
        return customerMap.get(customerId);
    }
    @Override
    public void save(Customer cs) {
        customerMap.put(cs.getCustomerId(),cs);
    }
}
