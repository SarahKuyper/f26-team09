package com.csc340.prestopaws.service;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.repository.ProviderRepository;

@Service
public class ProviderService {
    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    public Provider createProvider(Provider provider) {
        if (emailExists(provider.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account already uses this email.");
        }
        provider.setEmail(provider.getEmail().trim());
        provider.setPassword(PasswordHasher.encode(provider.getPassword()));
        return providerRepository.save(provider);
    }

    public boolean emailExists(String email) {
        return email != null && providerRepository.existsByEmailIgnoreCase(email.trim());
    }

    public Provider authenticate(String email, String password) {
        if (email == null || password == null) {
            return null;
        }
        Provider provider = providerRepository.findByEmailIgnoreCase(email.trim()).orElse(null);
        if (provider == null || provider.getPassword() == null
                || !PasswordHasher.matches(password, provider.getPassword())) {
            return null;
        }
        if (!PasswordHasher.isEncoded(provider.getPassword())) {
            provider.setPassword(PasswordHasher.encode(password));
            providerRepository.save(provider);
        }
        return provider;
    }

    public Provider getProviderById(Long id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Provider not found"));
    }

    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

    public Provider updateProvider(Long id, Provider updated) {
        Provider existing = getProviderById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        if (updated.getPassword() != null && !updated.getPassword().isBlank()) {
            existing.setPassword(PasswordHasher.encode(updated.getPassword()));
        }
        return providerRepository.save(existing);
    }

    public void deleteProvider(Long id) {
        if (!providerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Provider not found");
        }
        try {
            providerRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cannot delete: this provider has items referenced by existing orders.");
        }
    }
}