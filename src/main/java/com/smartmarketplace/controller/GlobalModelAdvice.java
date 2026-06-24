package com.smartmarketplace.controller;

import com.smartmarketplace.model.User;
import com.smartmarketplace.repository.BuyerRepository;
import com.smartmarketplace.repository.UserRepository;
import com.smartmarketplace.support.SessionUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {

    private final UserRepository userRepository;
    private final BuyerRepository buyerRepository;

    public GlobalModelAdvice(UserRepository userRepository, BuyerRepository buyerRepository) {
        this.userRepository = userRepository;
        this.buyerRepository = buyerRepository;
    }

    @ModelAttribute("currentUser")
    public User currentUser(HttpSession session) {
        Long id = SessionUtil.userId(session);
        if (id == null) {
            return null;
        }
        return userRepository.findById(id).orElse(null);
    }

    @ModelAttribute("role")
    public String role(HttpSession session) {
        return SessionUtil.role(session);
    }

    @ModelAttribute("cartCount")
    public int cartCount(HttpSession session) {
        Long id = SessionUtil.userId(session);
        if (id == null || !SessionUtil.isBuyer(session)) {
            return 0;
        }
        return buyerRepository.findById(id).map(buyer -> buyer.getKeranjang().getTotalItem()).orElse(0);
    }
}
