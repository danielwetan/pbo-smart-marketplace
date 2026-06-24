package com.smartmarketplace.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "bank_transfers")
public class BankTransfer extends Payment {

    private String namaBank;
    private String nomorRekening;
    private String buktiTransfer;

    public BankTransfer() {
        super();
    }

    public BankTransfer(double jumlah, String namaBank, String nomorRekening) {
        super(jumlah);
        this.namaBank = namaBank;
        this.nomorRekening = nomorRekening;
    }

    @Override
    public boolean prosesBayar() {
        if (getJumlah() <= 0) {
            return false;
        }
        setStatus("LUNAS");
        setTanggalBayar(LocalDateTime.now());
        return true;
    }

    @Override
    public boolean statusBayar() {
        return "LUNAS".equals(getStatus());
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public void setNomorRekening(String nomorRekening) {
        this.nomorRekening = nomorRekening;
    }

    public String getBuktiTransfer() {
        return buktiTransfer;
    }

    public void uploadBuktiTransfer(String buktiTransfer) {
        this.buktiTransfer = buktiTransfer;
    }
}
