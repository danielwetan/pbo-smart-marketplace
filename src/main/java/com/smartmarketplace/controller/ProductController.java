package com.smartmarketplace.controller;

import com.smartmarketplace.model.Product;
import com.smartmarketplace.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/produk")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product produk = productService.cariById(id);
        if (produk == null) {
            return "redirect:/";
        }
        model.addAttribute("produk", produk);
        return "product-detail";
    }
}
