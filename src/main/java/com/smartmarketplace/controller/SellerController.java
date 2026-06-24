package com.smartmarketplace.controller;

import com.smartmarketplace.model.Category;
import com.smartmarketplace.model.Product;
import com.smartmarketplace.service.CategoryService;
import com.smartmarketplace.service.ProductService;
import com.smartmarketplace.service.SellerService;
import com.smartmarketplace.support.SessionUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/seller")
public class SellerController {

    private final SellerService sellerService;
    private final CategoryService categoryService;
    private final ProductService productService;

    public SellerController(SellerService sellerService, CategoryService categoryService, ProductService productService) {
        this.sellerService = sellerService;
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        model.addAttribute("produkList", sellerService.produkMilik(SessionUtil.userId(session)));
        return "seller/dashboard";
    }

    @GetMapping("/produk/baru")
    public String formBaru(HttpSession session, Model model) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        model.addAttribute("produk", null);
        model.addAttribute("kategoriList", categoryService.semuaKategori());
        return "seller/product-form";
    }

    @PostMapping("/produk")
    public String simpan(@RequestParam String nama, @RequestParam String deskripsi, @RequestParam double harga,
                        @RequestParam int stok, @RequestParam(required = false) String gambarUrl,
                        @RequestParam(required = false) Long kategoriId, HttpSession session) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        Category kategori = kategoriId == null ? null : categoryService.cariById(kategoriId);
        Product produk = new Product(nama, deskripsi, harga, stok, gambarUrl, kategori);
        sellerService.tambahProduk(SessionUtil.userId(session), produk);
        return "redirect:/seller";
    }

    @GetMapping("/produk/{id}/edit")
    public String formEdit(@PathVariable Long id, HttpSession session, Model model) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        model.addAttribute("produk", productService.cariById(id));
        model.addAttribute("kategoriList", categoryService.semuaKategori());
        return "seller/product-form";
    }

    @PostMapping("/produk/{id}")
    public String update(@PathVariable Long id, @RequestParam String nama, @RequestParam String deskripsi,
                        @RequestParam double harga, @RequestParam int stok, @RequestParam(required = false) String gambarUrl,
                        @RequestParam(required = false) Long kategoriId, HttpSession session) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        Category kategori = kategoriId == null ? null : categoryService.cariById(kategoriId);
        Product data = new Product(nama, deskripsi, harga, stok, gambarUrl, kategori);
        sellerService.editProduk(SessionUtil.userId(session), id, data);
        return "redirect:/seller";
    }

    @PostMapping("/produk/{id}/hapus")
    public String hapus(@PathVariable Long id, HttpSession session) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        sellerService.hapusProduk(SessionUtil.userId(session), id);
        return "redirect:/seller";
    }

    @GetMapping("/kategori")
    public String kategori(HttpSession session, Model model) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        model.addAttribute("kategoriList", categoryService.semuaKategori());
        return "seller/categories";
    }

    @PostMapping("/kategori")
    public String tambahKategori(@RequestParam String nama, @RequestParam(required = false) String deskripsi, HttpSession session) {
        if (!SessionUtil.isSeller(session)) {
            return "redirect:/login";
        }
        categoryService.simpan(nama, deskripsi);
        return "redirect:/seller/kategori";
    }
}
