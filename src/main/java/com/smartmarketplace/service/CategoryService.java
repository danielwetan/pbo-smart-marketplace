package com.smartmarketplace.service;

import com.smartmarketplace.model.Category;
import com.smartmarketplace.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> semuaKategori() {
        return categoryRepository.findAll();
    }

    public Category cariById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public Category simpan(String nama, String deskripsi) {
        return categoryRepository.save(new Category(nama, deskripsi));
    }
}
