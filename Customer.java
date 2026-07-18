package org.example.entity;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String mobile;

    public Customer(String customerId,String name, String email, String mobile){
        this.customerId=customerId;
        this.name=name;
        this.email=email;
        this.mobile=mobile;
    }
    public String getCustomerId() {
        return customerId;
    }
}
