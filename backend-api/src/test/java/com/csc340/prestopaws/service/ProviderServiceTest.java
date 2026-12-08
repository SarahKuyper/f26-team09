package com.csc340.prestopaws.service;

import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.repository.ProviderRepository;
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

class ProviderServiceTest {

    private final ProviderRepository providerRepository = mock(ProviderRepository.class);
    private final ProviderService providerService = new ProviderService(providerRepository);

    @Test
    void storesNewPasswordsAsHashes() {
        Provider provider = providerWithPassword("correct-horse-battery");
        when(providerRepository.existsByEmailIgnoreCase("provider@example.com")).thenReturn(false);
        when(providerRepository.save(provider)).thenReturn(provider);

        Provider savedProvider = providerService.createProvider(provider);

        assertNotEquals("correct-horse-battery", savedProvider.getPassword());
        assertTrue(PasswordHasher.matches("correct-horse-battery", savedProvider.getPassword()));
    }

    @Test
    void upgradesLegacyPasswordAfterSuccessfulLogin() {
        Provider provider = providerWithPassword("legacy-password");
        when(providerRepository.findByEmailIgnoreCase("provider@example.com")).thenReturn(Optional.of(provider));
        when(providerRepository.save(provider)).thenReturn(provider);

        Provider authenticatedProvider = providerService.authenticate("provider@example.com", "legacy-password");

        assertSame(provider, authenticatedProvider);
        assertNotEquals("legacy-password", provider.getPassword());
        assertTrue(PasswordHasher.matches("legacy-password", provider.getPassword()));
        verify(providerRepository).save(provider);
    }

    @Test
    void rejectsIncorrectPassword() {
        Provider provider = providerWithPassword(PasswordHasher.encode("correct-password"));
        when(providerRepository.findByEmailIgnoreCase("provider@example.com")).thenReturn(Optional.of(provider));

        assertNull(providerService.authenticate("provider@example.com", "incorrect-password"));

        verify(providerRepository, never()).save(any(Provider.class));
    }

    private Provider providerWithPassword(String password) {
        Provider provider = new Provider();
        provider.setEmail("provider@example.com");
        provider.setPassword(password);
        return provider;
    }
}
