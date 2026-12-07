package com.csc340.prestopaws.controller;

import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.entity.Review;
import com.csc340.prestopaws.repository.OrderRepository;
import com.csc340.prestopaws.repository.ReviewRepository;
import com.csc340.prestopaws.service.ProviderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List; // <-- Make sure this import is here!

@Controller
@RequestMapping("/providers")
public class ProviderMvcController {

    private final ProviderService providerService;
    private final OrderRepository orderRepository;
    private final ReviewRepository reviewRepository;

    public ProviderMvcController(ProviderService providerService, OrderRepository orderRepository,
            ReviewRepository reviewRepository) {
        this.providerService = providerService;
        this.orderRepository = orderRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("provider", new Provider());
        model.addAttribute("editing", false);
        return "provider/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("provider") Provider provider,
            BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("editing", false);
            model.addAttribute("errors", result);
            return "provider/form";
        }
        Provider saved = providerService.createProvider(provider);
        return "redirect:/providers/" + saved.getId();
    }

    // MERGED METHOD: This now handles the profile and the statistics
    @GetMapping("/{id}")
    public String viewProfile(@PathVariable Long id, Model model) {
        try {
            // 1. Fetch the provider
            Provider provider = providerService.getProviderById(id);
            model.addAttribute("provider", provider);

            // 2. Fetch the statistics
            List<Object[]> salesStats = orderRepository.findSalesStatsByProviderId(id);
            List<Review> recentReviews = reviewRepository.findRecentReviewsByProviderId(id);

            // 3. Add them to the model
            model.addAttribute("salesStats", salesStats);
            model.addAttribute("recentReviews", recentReviews);

            return "provider/profile";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("provider", providerService.getProviderById(id));
            model.addAttribute("editing", true);
            return "provider/form";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
            @ModelAttribute("provider") Provider provider,
            BindingResult result, Model model) {

        // Manual validation for name and email only
        if (provider.getName() == null || provider.getName().isBlank()) {
            result.rejectValue("name", "required", "Name is required");
        }
        if (provider.getEmail() == null || provider.getEmail().isBlank()) {
            result.rejectValue("email", "required", "Email is required");
        } else if (!provider.getEmail().matches("^[^@]+@[^@]+\\.[^@]+$")) {
            result.rejectValue("email", "email", "Email should be valid");
        }

        if (result.hasErrors()) {
            provider.setId(id);
            model.addAttribute("editing", true);
            model.addAttribute("errors", result);
            return "provider/form";
        }

        try {
            providerService.updateProvider(id, provider);
            return "redirect:/providers/" + id;
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        try {
            providerService.deleteProvider(id);
        } catch (ResponseStatusException e) {
            System.err.println("Delete provider " + id + " failed: " + e.getReason());
        }
        return "redirect:/";
    }

    @GetMapping("/{id}/reviews")
    public String viewReviews(@PathVariable Long id, Model model) {
        try {
            Provider provider = providerService.getProviderById(id);
            model.addAttribute("provider", provider);

            // Fetch just the reviews for this page
            List<Review> recentReviews = reviewRepository.findRecentReviewsByProviderId(id);
            model.addAttribute("recentReviews", recentReviews);

            return "provider/reviews";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }
}