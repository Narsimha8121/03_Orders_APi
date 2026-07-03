package com.nt.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entities.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {

}
