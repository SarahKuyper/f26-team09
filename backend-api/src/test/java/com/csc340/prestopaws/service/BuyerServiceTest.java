package com.csc340.prestopaws.service;

import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.repository.BuyerRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BuyerServiceTest {

    private final BuyerRepository buyerRepository = mock(BuyerRepository.class);
    private final BuyerService buyerService = new BuyerService(buyerRepository);

    @Test
    void storesNewPasswordsAsHashes() {
        Buyer buyer = buyerWithPassword("correct-horse-battery");
        when(buyerRepository.save(buyer)).thenReturn(buyer);

        Buyer savedBuyer = buyerService.createBuyer(buyer);

        assertNotEquals("correct-horse-battery", savedBuyer.getPassword());
        assertTrue(PasswordHasher.matches("correct-horse-battery", savedBuyer.getPassword()));
    }

    @Test
    void upgradesLegacyPasswordAfterSuccessfulLogin() {
        Buyer buyer = buyerWithPassword("legacy-password");
        when(buyerRepository.findByEmailIgnoreCase("buyer@example.com")).thenReturn(Optional.of(buyer));
        when(buyerRepository.save(buyer)).thenReturn(buyer);

        Buyer authenticatedBuyer = buyerService.authenticate("buyer@example.com", "legacy-password");

        assertSame(buyer, authenticatedBuyer);
        assertNotEquals("legacy-password", buyer.getPassword());
        assertTrue(PasswordHasher.matches("legacy-password", buyer.getPassword()));
        verify(buyerRepository).save(buyer);
    }

    @Test
    void rejectsIncorrectPassword() {
        Buyer buyer = buyerWithPassword(PasswordHasher.encode("correct-password"));
        when(buyerRepository.findByEmailIgnoreCase("buyer@example.com")).thenReturn(Optional.of(buyer));

        assertNull(buyerService.authenticate("buyer@example.com", "incorrect-password"));

        verify(buyerRepository, never()).save(any(Buyer.class));
    }

    private Buyer buyerWithPassword(String password) {
        Buyer buyer = new Buyer();
        buyer.setEmail("buyer@example.com");
        buyer.setPassword(password);
        return buyer;
    }
}
