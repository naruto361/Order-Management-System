package org.example.repository;

import java.util.HashMap;
import java.util.Map;
import org.example.entity.Product;

public class InMemoryProductRepo implements ProductRepo{
    private Map<String, Product> productMap;
    public InMemoryProductRepo(){
        productMap = new HashMap<>();
    }
    @Override
    public void save(Product p) {
        productMap.put(p.getProductId(),p);
    }
    @Override
    public Product findById(String productId){
        return productMap.get(productId);
    }
}
