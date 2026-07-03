package com.nt.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entities.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {

	Customer findByEmail(String email);

}
