package com.wealth.portfolio.repository;

import java.util.List;

import com.wealth.portfolio.entity.TradeOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeOrderRepository extends JpaRepository<TradeOrder, Long> {

    List<TradeOrder> findTop10ByCustomerIdOrderByCreatedAtDesc(Long customerId);
}
