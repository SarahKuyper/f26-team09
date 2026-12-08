package com.csc340.prestopaws.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.csc340.prestopaws.entity.Provider;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
    boolean existsByEmailIgnoreCase(String email);

    Optional<Provider> findByEmailIgnoreCase(String email);
}
