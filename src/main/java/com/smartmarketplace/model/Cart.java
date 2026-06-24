package com.smartmarketplace.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "cart_id")
    private List<CartItem> items = new ArrayList<>();

    public Cart() {
    }

    public void tambahItem(Product produk, int jumlah) {
        for (CartItem item : items) {
            if (item.getProduk().getId().equals(produk.getId())) {
                item.setJumlah(item.getJumlah() + jumlah);
                return;
            }
        }
        items.add(new CartItem(produk, jumlah));
    }

    public void hapusItem(Long cartItemId) {
        items.removeIf(item -> item.getId() != null && item.getId().equals(cartItemId));
    }

    public void updateJumlah(Long cartItemId, int jumlah) {
        for (CartItem item : items) {
            if (item.getId() != null && item.getId().equals(cartItemId)) {
                if (jumlah <= 0) {
                    hapusItem(cartItemId);
                } else {
                    item.setJumlah(jumlah);
                }
                return;
            }
        }
    }

    public double hitungTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubTotal();
        }
        return total;
    }

    public void kosongkanKeranjang() {
        items.clear();
    }

    public List<CartItem> getItems() {
        return items;
    }

    public int getTotalItem() {
        int total = 0;
        for (CartItem item : items) {
            total += item.getJumlah();
        }
        return total;
    }

    public Long getId() {
        return id;
    }
}
