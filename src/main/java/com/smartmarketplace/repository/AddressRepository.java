package com.smartmarketplace.repository;

import com.smartmarketplace.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
