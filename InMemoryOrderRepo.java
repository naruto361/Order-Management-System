package org.example.repository;

import org.example.entity.Order;

import java.util.HashMap;
import java.util.Map;
public class InMemoryOrderRepo implements OrderRepo{
    private Map <String, Order> orderMap;
    public InMemoryOrderRepo(){
        orderMap = new HashMap<>();
    }
    @Override
    public void save(Order o){
        orderMap.put(o.getOrderId(),o);
    }
    @Override
    public Order findById(String orderId) {
        return orderMap.get(orderId);
    }

}
