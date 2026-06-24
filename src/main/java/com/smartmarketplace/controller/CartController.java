package com.smartmarketplace.controller;

import com.smartmarketplace.model.Cart;
import com.smartmarketplace.service.CartService;
import com.smartmarketplace.support.SessionUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/keranjang")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public String lihat(HttpSession session, Model model) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        Cart cart = cartService.lihatKeranjang(SessionUtil.userId(session));
        model.addAttribute("cart", cart);
        return "cart";
    }

    @PostMapping("/tambah")
    public String tambah(@RequestParam Long produkId, @RequestParam(defaultValue = "1") int jumlah, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        cartService.tambahItem(SessionUtil.userId(session), produkId, jumlah);
        return "redirect:/keranjang";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long cartItemId, @RequestParam int jumlah, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        cartService.updateJumlah(SessionUtil.userId(session), cartItemId, jumlah);
        return "redirect:/keranjang";
    }

    @PostMapping("/hapus")
    public String hapus(@RequestParam Long cartItemId, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        cartService.hapusItem(SessionUtil.userId(session), cartItemId);
        return "redirect:/keranjang";
    }

    @PostMapping("/kosongkan")
    public String kosongkan(HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        cartService.kosongkan(SessionUtil.userId(session));
        return "redirect:/keranjang";
    }
}
