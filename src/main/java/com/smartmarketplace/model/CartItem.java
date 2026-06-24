package com.smartmarketplace.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int jumlah;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product produk;

    public CartItem() {
    }

    public CartItem(Product produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public double getSubTotal() {
        return produk.getHarga() * jumlah;
    }

    public Long getId() {
        return id;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public Product getProduk() {
        return produk;
    }
}
