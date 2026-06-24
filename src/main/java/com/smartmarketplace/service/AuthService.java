package com.smartmarketplace.service;

import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.model.Seller;
import com.smartmarketplace.model.User;
import com.smartmarketplace.repository.BuyerRepository;
import com.smartmarketplace.repository.SellerRepository;
import com.smartmarketplace.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BuyerRepository buyerRepository;
    private final SellerRepository sellerRepository;

    public AuthService(UserRepository userRepository, BuyerRepository buyerRepository, SellerRepository sellerRepository) {
        this.userRepository = userRepository;
        this.buyerRepository = buyerRepository;
        this.sellerRepository = sellerRepository;
    }

    public boolean emailTerdaftar(String email) {
        return userRepository.existsByEmail(email);
    }

    public Buyer registerBuyer(String nama, String email, String password, String noTelepon) {
        Buyer buyer = new Buyer(nama, email, password, noTelepon);
        buyer.register();
        return buyerRepository.save(buyer);
    }

    public Seller registerSeller(String nama, String email, String password, String noTelepon, String namaToko, String deskripsiToko) {
        Seller seller = new Seller(nama, email, password, noTelepon, namaToko, deskripsiToko);
        seller.register();
        return sellerRepository.save(seller);
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null && user.login(email, password)) {
            return user;
        }
        return null;
    }
}
