package com.smartmarketplace.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int jumlah;
    private double hargaSatuan;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product produk;

    public OrderItem() {
    }

    public OrderItem(Product produk, int jumlah, double hargaSatuan) {
        this.produk = produk;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
    }

    public double getSubTotal() {
        return hargaSatuan * jumlah;
    }

    public Long getId() {
        return id;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public Product getProduk() {
        return produk;
    }
}
