package com.csc340.prestopaws.repository;

import com.csc340.prestopaws.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByBuyerId(Long buyerId);

    @Query("select case when count(oi) > 0 then true else false end from OrderItem oi "
            + "where oi.order.buyer.id = :buyerId and oi.item.id = :itemId")
    boolean existsPurchaseByBuyerAndItem(@Param("buyerId") Long buyerId, @Param("itemId") Long itemId);
}
    // Fixed: Added @Query INSIDE the interface
    @Query("SELECT oi.item.name, SUM(oi.quantity) FROM OrderItem oi " +
            "WHERE oi.item.provider.id = :providerId " +
            "GROUP BY oi.item.id, oi.item.name")
    List<Object[]> findSalesStatsByProviderId(@Param("providerId") Long providerId);
}
