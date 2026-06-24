package com.smartmarketplace.controller;

import com.smartmarketplace.model.Order;
import com.smartmarketplace.service.OrderService;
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
@RequestMapping("/pesanan")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String riwayat(HttpSession session, Model model) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        model.addAttribute("pesananList", orderService.riwayat(SessionUtil.userId(session)));
        return "orders";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, HttpSession session, Model model) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        Order order = orderService.cariById(id);
        if (order == null) {
            return "redirect:/pesanan";
        }
        model.addAttribute("order", order);
        return "order-detail";
    }

    @PostMapping("/{id}/bayar")
    public String bayar(@PathVariable Long id, @RequestParam(required = false) String buktiTransfer, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        orderService.bayar(id, buktiTransfer);
        return "redirect:/pesanan/" + id;
    }
}
