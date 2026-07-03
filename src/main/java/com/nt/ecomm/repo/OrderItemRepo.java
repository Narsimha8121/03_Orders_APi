package com.nt.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entities.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {

}
