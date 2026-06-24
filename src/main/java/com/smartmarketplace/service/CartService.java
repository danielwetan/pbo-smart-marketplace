package com.smartmarketplace.service;

import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.model.Cart;
import com.smartmarketplace.model.Product;
import com.smartmarketplace.repository.BuyerRepository;
import com.smartmarketplace.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartService {

    private final BuyerRepository buyerRepository;
    private final ProductRepository productRepository;

    public CartService(BuyerRepository buyerRepository, ProductRepository productRepository) {
        this.buyerRepository = buyerRepository;
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public Cart lihatKeranjang(Long buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        Cart cart = buyer.getKeranjang();
        cart.getItems().size();
        return cart;
    }

    @Transactional
    public void tambahItem(Long buyerId, Long produkId, int jumlah) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        Product produk = productRepository.findById(produkId).orElseThrow();
        buyer.getKeranjang().tambahItem(produk, jumlah);
    }

    @Transactional
    public void updateJumlah(Long buyerId, Long cartItemId, int jumlah) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.getKeranjang().updateJumlah(cartItemId, jumlah);
    }

    @Transactional
    public void hapusItem(Long buyerId, Long cartItemId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.getKeranjang().hapusItem(cartItemId);
    }

    @Transactional
    public void kosongkan(Long buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.getKeranjang().kosongkanKeranjang();
    }
}
