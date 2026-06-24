package com.smartmarketplace.controller;

import com.smartmarketplace.model.Product;
import com.smartmarketplace.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String index(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Product> produkList = productService.cari(q);
        model.addAttribute("produkList", produkList);
        model.addAttribute("q", q);
        return "index";
    }
}
