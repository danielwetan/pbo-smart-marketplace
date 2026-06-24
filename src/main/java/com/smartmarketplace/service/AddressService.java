package com.smartmarketplace.service;

import com.smartmarketplace.model.Address;
import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.repository.BuyerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AddressService {

    private final BuyerRepository buyerRepository;

    public AddressService(BuyerRepository buyerRepository) {
        this.buyerRepository = buyerRepository;
    }

    @Transactional(readOnly = true)
    public List<Address> daftarAlamat(Long buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.getAlamatList().size();
        return buyer.getAlamatList();
    }

    @Transactional
    public void tambah(Long buyerId, Address alamat) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.tambahAlamat(alamat);
    }

    @Transactional
    public void hapus(Long buyerId, Long addressId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        buyer.getAlamatList().removeIf(alamat -> alamat.getId() != null && alamat.getId().equals(addressId));
    }
}
