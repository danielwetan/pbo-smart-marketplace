package com.smartmarketplace.service;

import com.smartmarketplace.model.Product;
import com.smartmarketplace.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> semuaProduk() {
        return productRepository.findAll();
    }

    public List<Product> cari(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return productRepository.findAll();
        }
        return productRepository.findByNamaContainingIgnoreCase(keyword.trim());
    }

    public Product cariById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
}
