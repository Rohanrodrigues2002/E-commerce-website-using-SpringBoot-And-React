package com.ecommerce.Backend.repository;

import com.ecommerce.Backend.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
