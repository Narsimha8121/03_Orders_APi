package com.nt.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entities.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

}
