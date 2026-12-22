package com.zainmorshed.order_management_system.entity;

import com.zainmorshed.order_management_system.entity.Order;

public class OrderItem {
    private Long id;
    private Order order;
    private String product;
    private int quantity;
    private double price;
    
    
    public OrderItem(){}


    public OrderItem(Long id, Order order, String product, int quantity, double price) {
        this.id = id;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Order getOrder() {
        return order;
    }


    public void setOrder(Order order) {
        this.order = order;
    }


    public String getProduct() {
        return product;
    }


    public void setProduct(String product) {
        this.product = product;
    }


    public int getQuantity() {
        return quantity;
    }


    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        this.price = price;
    }

    
}
