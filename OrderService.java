package org.example.service;

public class OrderService {
    private CustomerRepo customerRepo;
    private OrderRepo orderRepo;
    private ProductRepo productRepo;

    public OrderService(CustomerRepo customerRepo, OrderRepo orderRepo, ProductRepo productRepo){
        this.CustomerRepo = customerRepo;
        this.OrderRepo = orderRepo;
        this.ProductRepo = productRepo;
    }
    public void createOrder(){

    }

}
