package org.example.entity;

public class OrderItem {
    private String orderItemId;
    private String productId;
    private Integer quantity;
    private Double itemPrice;
    public OrderItem(String orderItemId,String productId, Integer quantity, Double itemPrice){
        this.orderItemId = orderItemId;
        this.productId = productId;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
    }
    public String getOrderItemId(){
        return orderItemId;
    }
    public Double getUnitPrice(){
        return itemPrice;
    }
    public Integer getQuantity(){
        return quantity;
    }
}
