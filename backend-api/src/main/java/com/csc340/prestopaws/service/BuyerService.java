package com.csc340.prestopaws.service;

import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.repository.BuyerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BuyerService {

    private final BuyerRepository buyerRepository;

    public BuyerService(BuyerRepository buyerRepository) {
        this.buyerRepository = buyerRepository;
    }

    public Buyer createBuyer(Buyer buyer) {
        buyer.setPassword(PasswordHasher.encode(buyer.getPassword()));
        return buyerRepository.save(buyer);
    }

    public Buyer updateBuyer(Buyer buyer) {
        return buyerRepository.save(buyer);
    }

    public boolean emailExists(String email) {
        return buyerRepository.existsByEmailIgnoreCase(email);
    }

    public boolean emailExistsForOtherBuyer(String email, Long buyerId) {
        return buyerRepository.findByEmailIgnoreCase(email)
                .filter(existing -> !existing.getId().equals(buyerId))
                .isPresent();
    }

    public Buyer authenticate(String email, String password) {
        Buyer buyer = buyerRepository.findByEmailIgnoreCase(email).orElse(null);
        if (buyer == null || password == null || buyer.getPassword() == null
                || !PasswordHasher.matches(password, buyer.getPassword())) {
            return null;
        }
        if (!PasswordHasher.isEncoded(buyer.getPassword())) {
            buyer.setPassword(PasswordHasher.encode(password));
            buyerRepository.save(buyer);
        }
        return buyer;
    }

    public Buyer getBuyerById(Long id) {
        return buyerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Buyer not found"));
    }

    public List<Buyer> getAllBuyers() {
        return buyerRepository.findAll();
    }
}
