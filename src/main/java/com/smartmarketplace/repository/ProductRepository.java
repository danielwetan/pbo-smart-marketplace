package com.smartmarketplace.repository;

import com.smartmarketplace.model.Product;
import com.smartmarketplace.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNamaContainingIgnoreCase(String nama);

    List<Product> findBySeller(Seller seller);
}
