package com.smartmarketplace.controller;

import com.smartmarketplace.model.Cart;
import com.smartmarketplace.model.Order;
import com.smartmarketplace.service.AddressService;
import com.smartmarketplace.service.CartService;
import com.smartmarketplace.service.OrderService;
import com.smartmarketplace.support.SessionUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CheckoutController {

    private final CartService cartService;
    private final AddressService addressService;
    private final OrderService orderService;

    public CheckoutController(CartService cartService, AddressService addressService, OrderService orderService) {
        this.cartService = cartService;
        this.addressService = addressService;
        this.orderService = orderService;
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        Long buyerId = SessionUtil.userId(session);
        Cart cart = cartService.lihatKeranjang(buyerId);
        if (cart.getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Keranjang masih kosong.");
            return "redirect:/keranjang";
        }
        model.addAttribute("cart", cart);
        model.addAttribute("alamatList", addressService.daftarAlamat(buyerId));
        return "checkout";
    }

    @PostMapping("/checkout")
    public String proses(@RequestParam(required = false) Long alamatId, @RequestParam String namaBank,
                        @RequestParam String nomorRekening, HttpSession session, RedirectAttributes redirectAttributes) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        Order order = orderService.checkout(SessionUtil.userId(session), namaBank, nomorRekening);
        if (order == null) {
            redirectAttributes.addFlashAttribute("error", "Keranjang masih kosong.");
            return "redirect:/keranjang";
        }
        return "redirect:/pesanan/" + order.getId();
    }
}
