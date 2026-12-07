package com.csc340.prestopaws.repository;

import com.csc340.prestopaws.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByBuyerId(Long buyerId);

    // Fixed: Added @Query INSIDE the interface
    @Query("SELECT oi.item.name, SUM(oi.quantity) FROM OrderItem oi " +
            "WHERE oi.item.provider.id = :providerId " +
            "GROUP BY oi.item.id, oi.item.name")
    List<Object[]> findSalesStatsByProviderId(@Param("providerId") Long providerId);
}