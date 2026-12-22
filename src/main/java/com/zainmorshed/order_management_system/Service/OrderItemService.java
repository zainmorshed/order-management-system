package com.zainmorshed.order_management_system.Service;

import com.zainmorshed.order_management_system.repository.OrderItemRepository;
import com.zainmorshed.order_management_system.entity.OrderItem;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class OrderItemService {

    
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public OrderItem createOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
        
    }

    public List<OrderItem> getOrderItems() {
        return orderItemRepository.findAll();
    }

    public Optional<OrderItem> getOrderById(Long id) {
        return orderItemRepository.findById(id);
    }

    public void deleteById(Long id) {
        orderItemRepository.deleteById(id);
    }
}
