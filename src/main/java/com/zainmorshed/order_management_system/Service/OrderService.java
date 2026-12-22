package com.zainmorshed.order_management_system.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zainmorshed.order_management_system.entity.Order;
import com.zainmorshed.order_management_system.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}