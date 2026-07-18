package org.example.entity;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private List<OrderItem> orderItemList;
    private Double amount;
    private String customerId;
    private OrderStatus orderStatus;
    public Order(String orderId,String customerId){
        this.orderId = orderId;
        this.orderItemList = new ArrayList<>();
        this.orderStatus = OrderStatus.CREATED;
        this.customerId = customerId;
    }
    public String getOrderId(){
        return orderId;
    }
    public Double getAmount(){
        return amount;
    }
    public OrderStatus getOrderStatus() {return orderStatus; }
    public void updateStatus(OrderStatus nextStep) {
        orderStatus = nextStep;
    }
    public void addItem(OrderItem item) {
        orderItemList.add(item);
        amount += item.getQuantity()*item.getUnitPrice();
    }
    public void removeItem(OrderItem item) {
        amount -= item.getQuantity()*item.getUnitPrice();
        orderItemList.remove(item);
    }
    /*public void orderCancelled(){
        orderStatus=OrderStatus.CANCELLED;
    }
    public void orderPaid(){
        orderStatus=OrderStatus.PAID;
    }*/

}
