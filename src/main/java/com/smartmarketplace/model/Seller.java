package com.smartmarketplace.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sellers")
public class Seller extends User {

    private String namaToko;
    private String deskripsiToko;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> produkList = new ArrayList<>();

    public Seller() {
        super();
    }

    public Seller(String nama, String email, String password, String noTelepon, String namaToko, String deskripsiToko) {
        super(nama, email, password, noTelepon);
        this.namaToko = namaToko;
        this.deskripsiToko = deskripsiToko;
    }

    public boolean tambahProduk(Product produk) {
        produk.setSeller(this);
        return produkList.add(produk);
    }

    public boolean editProduk(Long id, Product produk) {
        for (Product p : produkList) {
            if (p.getId() != null && p.getId().equals(id)) {
                p.setNama(produk.getNama());
                p.setDeskripsi(produk.getDeskripsi());
                p.setHarga(produk.getHarga());
                p.setStok(produk.getStok());
                p.setGambarUrl(produk.getGambarUrl());
                p.setCategory(produk.getCategory());
                return true;
            }
        }
        return false;
    }

    public boolean hapusProduk(Long id) {
        return produkList.removeIf(p -> p.getId() != null && p.getId().equals(id));
    }

    public String getNamaToko() {
        return namaToko;
    }

    public void setNamaToko(String namaToko) {
        this.namaToko = namaToko;
    }

    public String getDeskripsiToko() {
        return deskripsiToko;
    }

    public void setDeskripsiToko(String deskripsiToko) {
        this.deskripsiToko = deskripsiToko;
    }

    public List<Product> getProdukList() {
        return produkList;
    }
}
