package com.zainmorshed.order_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository; //provides built-in db operations, such as: save(), findById(), findAll(), deleteById()
import org.springframework.stereotype.Repository;
import com.zainmorshed.order_management_system.entity.OrderItem;


//JpaRepository is an interface, so your repository must also be an interface when extending it.
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{
    
}


// - JpaRepository = provides database functionality.
// - @Repository = marks a component as a repository.