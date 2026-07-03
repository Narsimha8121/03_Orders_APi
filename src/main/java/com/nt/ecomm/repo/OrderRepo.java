package com.nt.ecomm.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entities.Order;

public interface OrderRepo extends JpaRepository<Order, Integer> {

	public Order findByRazorPayOrderId(String razorPayOrderId);

	public List<Order> findByEmail(String email);
}
