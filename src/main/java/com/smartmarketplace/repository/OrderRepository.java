package com.smartmarketplace.repository;

import com.smartmarketplace.model.Buyer;
import com.smartmarketplace.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByBuyerOrderByTanggalPesanDesc(Buyer buyer);
}
