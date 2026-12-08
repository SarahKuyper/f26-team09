package com.csc340.prestopaws.repository;

import com.csc340.prestopaws.entity.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BuyerRepository extends JpaRepository<Buyer, Long> {
    boolean existsByEmailIgnoreCase(String email);

    Optional<Buyer> findByEmailIgnoreCase(String email);
}
