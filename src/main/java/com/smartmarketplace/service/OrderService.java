package com.smartmarketplace.service;

import com.smartmarketplace.model.BankTransfer;
import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.model.Cart;
import com.smartmarketplace.model.CartItem;
import com.smartmarketplace.model.Order;
import com.smartmarketplace.model.Payment;
import com.smartmarketplace.repository.BuyerRepository;
import com.smartmarketplace.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrderService {

    private final BuyerRepository buyerRepository;
    private final OrderRepository orderRepository;

    public OrderService(BuyerRepository buyerRepository, OrderRepository orderRepository) {
        this.buyerRepository = buyerRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order checkout(Long buyerId, String namaBank, String nomorRekening) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        Cart cart = buyer.getKeranjang();
        if (cart.getItems().isEmpty()) {
            return null;
        }
        double total = cart.hitungTotal();
        BankTransfer pembayaran = new BankTransfer(total, namaBank, nomorRekening);
        Order order = buyer.buatPesanan(cart, pembayaran);
        for (CartItem item : cart.getItems()) {
            item.getProduk().kurangiStok(item.getJumlah());
        }
        Order tersimpan = orderRepository.save(order);
        cart.kosongkanKeranjang();
        return tersimpan;
    }

    @Transactional
    public void bayar(Long orderId, String buktiTransfer) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        Payment pembayaran = order.getPembayaran();
        if (pembayaran instanceof BankTransfer bankTransfer && buktiTransfer != null && !buktiTransfer.isBlank()) {
            bankTransfer.uploadBuktiTransfer(buktiTransfer);
        }
        if (pembayaran.prosesBayar()) {
            order.updateStatus("DIBAYAR");
        }
    }

    @Transactional(readOnly = true)
    public List<Order> riwayat(Long buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        List<Order> daftar = orderRepository.findByBuyerOrderByTanggalPesanDesc(buyer);
        for (Order order : daftar) {
            order.getItems().size();
        }
        return daftar;
    }

    @Transactional(readOnly = true)
    public Order cariById(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order != null) {
            order.getItems().size();
        }
        return order;
    }
}
