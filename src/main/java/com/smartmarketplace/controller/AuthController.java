package com.smartmarketplace.controller;

import com.smartmarketplace.model.Seller;
import com.smartmarketplace.model.User;
import com.smartmarketplace.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password,
                        HttpSession session, RedirectAttributes redirectAttributes) {
        User user = authService.login(email, password);
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Email atau password salah.");
            return "redirect:/login";
        }
        simpanSession(session, user);
        return user instanceof Seller ? "redirect:/seller" : "redirect:/";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String role, @RequestParam String nama, @RequestParam String email,
                          @RequestParam String password, @RequestParam(required = false) String noTelepon,
                          @RequestParam(required = false) String namaToko, @RequestParam(required = false) String deskripsiToko,
                          HttpSession session, RedirectAttributes redirectAttributes) {
        if (authService.emailTerdaftar(email)) {
            redirectAttributes.addFlashAttribute("error", "Email sudah terdaftar.");
            return "redirect:/register";
        }
        User user;
        if ("SELLER".equals(role)) {
            user = authService.registerSeller(nama, email, password, noTelepon, namaToko, deskripsiToko);
        } else {
            user = authService.registerBuyer(nama, email, password, noTelepon);
        }
        simpanSession(session, user);
        return user instanceof Seller ? "redirect:/seller" : "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private void simpanSession(HttpSession session, User user) {
        session.setAttribute("userId", user.getId());
        session.setAttribute("role", user instanceof Seller ? "SELLER" : "BUYER");
        session.setAttribute("nama", user.getNama());
    }
}
