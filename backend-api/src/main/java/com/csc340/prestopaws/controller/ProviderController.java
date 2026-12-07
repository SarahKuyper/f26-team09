package com.csc340.prestopaws.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.csc340.prestopaws.service.ProviderService;
import com.csc340.prestopaws.repository.OrderRepository;
import com.csc340.prestopaws.repository.ReviewRepository;
import com.csc340.prestopaws.entity.Review;

import java.util.List;

@Controller
@RequestMapping("/providers")
public class ProviderMvcController {

    private final ProviderService providerService;
    private final OrderRepository orderRepository;
    private final ReviewRepository reviewRepository;

    // Dependency Injection
    public ProviderMvcController(ProviderService providerService, 
                                 OrderRepository orderRepository, 
                                 ReviewRepository reviewRepository) {
        this.providerService = providerService;
        this.orderRepository = orderRepository;
        this.reviewRepository = reviewRepository;
    }

    // ... (keep your existing /new, /edit, /delete methods here) ...

    @GetMapping("/{id}")
    public String viewProfile(@PathVariable Long id, Model model) {
        // 1. Fetch the statistics
        List<Object[]> salesStats = orderRepository.findSalesStatsByProviderId(id);
        List<Review> recentReviews = reviewRepository.findRecentReviewsByProviderId(id);
        
        // 2. Add them to the model
        model.addAttribute("salesStats", salesStats);
        model.addAttribute("recentReviews", recentReviews);
        
        // 3. Pass the provider object (using the id from the URL)
        model.addAttribute("provider", providerService.getProviderById(id));
        
        return "provider/profile";
    }
}