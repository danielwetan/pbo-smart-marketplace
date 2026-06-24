package com.smartmarketplace.service;

import com.smartmarketplace.model.Product;
import com.smartmarketplace.model.Seller;
import com.smartmarketplace.repository.SellerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public Seller cariById(Long id) {
        return sellerRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Product> produkMilik(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId).orElseThrow();
        seller.getProdukList().size();
        return seller.getProdukList();
    }

    @Transactional
    public void tambahProduk(Long sellerId, Product produk) {
        Seller seller = sellerRepository.findById(sellerId).orElseThrow();
        seller.tambahProduk(produk);
    }

    @Transactional
    public void editProduk(Long sellerId, Long produkId, Product data) {
        Seller seller = sellerRepository.findById(sellerId).orElseThrow();
        seller.editProduk(produkId, data);
    }

    @Transactional
    public void hapusProduk(Long sellerId, Long produkId) {
        Seller seller = sellerRepository.findById(sellerId).orElseThrow();
        seller.hapusProduk(produkId);
    }
}
