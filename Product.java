package org.example.entity;

public class Product {
    private String productId;
    private String name;
    private String description;
    private Integer stock;
    private Double unitPrice;
    public Product(String productId,String name, String description,Integer stock, Double unitPrice){
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.unitPrice = unitPrice;
    }
    public String getProductId(){
        return productId;
    }
    public Double getProductPrice(){
        return unitPrice;
    }
    public Integer getStockItems(){
        return stock;
    }
    public Boolean isAvailable(int num) {
        return stock>=num;
    }
    public void increaseStock(Integer num){
        stock += num;
    }
    public void decreaseStock(Integer num){
        stock -= num;
    }
}
