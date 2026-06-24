package com.smartmarketplace.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "buyers")
public class Buyer extends User {

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "cart_id")
    private Cart keranjang;

    @OneToMany(mappedBy = "buyer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> alamatList = new ArrayList<>();

    public Buyer() {
        super();
        this.keranjang = new Cart();
    }

    public Buyer(String nama, String email, String password, String noTelepon) {
        super(nama, email, password, noTelepon);
        this.keranjang = new Cart();
    }

    public Cart getKeranjang() {
        return keranjang;
    }

    public void tambahAlamat(Address alamat) {
        alamat.setBuyer(this);
        this.alamatList.add(alamat);
    }

    public List<Address> getAlamatList() {
        return alamatList;
    }

    public Order buatPesanan(Cart cart, Payment payment) {
        Order order = new Order();
        order.setBuyer(this);
        for (CartItem item : cart.getItems()) {
            OrderItem orderItem = new OrderItem(item.getProduk(), item.getJumlah(), item.getProduk().getHarga());
            order.tambahItem(orderItem);
        }
        order.setPembayaran(payment);
        order.hitungTotal();
        order.updateStatus("MENUNGGU_PEMBAYARAN");
        return order;
    }
}
