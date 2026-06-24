## Teknologi

- Java 17
- Spring Boot 3.3 (Spring MVC)
- Thymeleaf
- Tailwind CSS (CDN)
- Spring Data JPA + H2 Database (in-memory)
- Maven
- Docker

## Cara Menjalankan (Docker)

Pastikan Docker sudah terpasang, lalu dari folder ini jalankan:

```
docker compose up --build
```

Buka browser ke `http://localhost:8080`.


## Cara Menjalankan (Tanpa Docker)

Butuh JDK 17 dan Maven:

```
mvn spring-boot:run
```

## Akun Demo

Data contoh otomatis dibuat saat aplikasi dijalankan.

- Pembeli (Buyer): `andi@mail.com` / `123456`
- Penjual (Seller): `budi@toko.com` / `123456`
- Penjual (Seller): `siti@toko.com` / `123456`

## Fitur

1. Registrasi & Login (Buyer / Seller)
2. Manajemen Produk oleh Seller (tambah, edit, hapus)
3. Manajemen Kategori Produk
4. Katalog & Detail Produk
5. Pencarian Produk
6. Keranjang Belanja
7. Manajemen Alamat Pengiriman
8. Checkout & Pembuatan Pesanan
9. Pembayaran Transfer Bank & Riwayat Pesanan

## Struktur Kelas (OOP)

- `User` (abstract) -> `Buyer`, `Seller`
- `Payment` (abstract) implements `Payable` -> `BankTransfer`
- `Product`, `Category`, `Cart`, `CartItem`, `Order`, `OrderItem`, `Address`

## Struktur Folder

```
src/main/java/com/smartmarketplace
├── model        kelas domain (OOP)
├── repository   Spring Data JPA repository
├── service      logika bisnis
├── controller   Spring MVC controller
├── config       data awal (DataSeeder)
└── support      utilitas session
src/main/resources
├── templates    halaman Thymeleaf
└── application.properties
```
