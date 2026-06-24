package com.smartmarketplace.config;

import com.smartmarketplace.model.Address;
import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.model.Category;
import com.smartmarketplace.model.Product;
import com.smartmarketplace.model.Seller;
import com.smartmarketplace.repository.BuyerRepository;
import com.smartmarketplace.repository.CategoryRepository;
import com.smartmarketplace.repository.SellerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final SellerRepository sellerRepository;
    private final BuyerRepository buyerRepository;

    public DataSeeder(CategoryRepository categoryRepository, SellerRepository sellerRepository, BuyerRepository buyerRepository) {
        this.categoryRepository = categoryRepository;
        this.sellerRepository = sellerRepository;
        this.buyerRepository = buyerRepository;
    }

    @Override
    public void run(String... args) {
        Category elektronik = categoryRepository.save(new Category("Elektronik", "Perangkat dan aksesoris elektronik"));
        Category fashion = categoryRepository.save(new Category("Fashion", "Pakaian dan aksesoris"));
        Category makanan = categoryRepository.save(new Category("Makanan & Minuman", "Makanan dan minuman"));

        Seller tokoBudi = new Seller("Budi Santoso", "budi@toko.com", "123456", "081200000001",
                "Toko Budi Elektronik", "Menjual aneka gadget dan aksesoris elektronik");
        tokoBudi.tambahProduk(new Product("Headset Gaming", "Headset gaming dengan suara jernih dan mic noise cancelling",
                250000, 15, "https://picsum.photos/seed/headset/600/400", elektronik));
        tokoBudi.tambahProduk(new Product("Keyboard Mekanik RGB", "Keyboard mekanik switch biru dengan lampu RGB",
                450000, 8, "https://picsum.photos/seed/keyboard/600/400", elektronik));
        tokoBudi.tambahProduk(new Product("Mouse Wireless", "Mouse wireless ringan dan responsif",
                120000, 25, "https://picsum.photos/seed/mouse/600/400", elektronik));
        sellerRepository.save(tokoBudi);

        Seller tokoSiti = new Seller("Siti Aminah", "siti@toko.com", "123456", "081200000002",
                "Toko Siti Fashion", "Fashion kekinian harga terjangkau");
        tokoSiti.tambahProduk(new Product("Kaos Polos Premium", "Kaos katun combed 30s nyaman dipakai",
                75000, 40, "https://picsum.photos/seed/kaos/600/400", fashion));
        tokoSiti.tambahProduk(new Product("Topi Baseball", "Topi baseball bahan kanvas",
                55000, 30, "https://picsum.photos/seed/topi/600/400", fashion));
        tokoSiti.tambahProduk(new Product("Kopi Robusta 200gr", "Kopi robusta asli pilihan, fresh roasted",
                60000, 50, "https://picsum.photos/seed/kopi/600/400", makanan));
        sellerRepository.save(tokoSiti);

        Buyer andi = new Buyer("Andi Pratama", "andi@mail.com", "123456", "081200000003");
        andi.tambahAlamat(new Address("Rumah", "Jl. Merdeka No. 10", "Bandung", "Jawa Barat", "40111"));
        buyerRepository.save(andi);
    }
}
