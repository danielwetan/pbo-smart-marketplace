package com.smartmarketplace.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String namaLabel;
    private String jalan;
    private String kota;
    private String provinsi;
    private String kodePos;

    @ManyToOne
    @JoinColumn(name = "buyer_id")
    private Buyer buyer;

    public Address() {
    }

    public Address(String namaLabel, String jalan, String kota, String provinsi, String kodePos) {
        this.namaLabel = namaLabel;
        this.jalan = jalan;
        this.kota = kota;
        this.provinsi = provinsi;
        this.kodePos = kodePos;
    }

    public String getAlamatLengkap() {
        return jalan + ", " + kota + ", " + provinsi + " " + kodePos;
    }

    public Long getId() {
        return id;
    }

    public String getNamaLabel() {
        return namaLabel;
    }

    public void setLabel(String namaLabel) {
        this.namaLabel = namaLabel;
    }

    public String getJalan() {
        return jalan;
    }

    public void setJalan(String jalan) {
        this.jalan = jalan;
    }

    public String getKota() {
        return kota;
    }

    public void setKota(String kota) {
        this.kota = kota;
    }

    public String getProvinsi() {
        return provinsi;
    }

    public void setProvinsi(String provinsi) {
        this.provinsi = provinsi;
    }

    public String getKodePos() {
        return kodePos;
    }

    public void setKodePos(String kodePos) {
        this.kodePos = kodePos;
    }

    public Buyer getBuyer() {
        return buyer;
    }

    public void setBuyer(Buyer buyer) {
        this.buyer = buyer;
    }
}
