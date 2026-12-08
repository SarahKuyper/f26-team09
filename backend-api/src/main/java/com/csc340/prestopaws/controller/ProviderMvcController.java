package com.csc340.prestopaws.controller;

import com.csc340.prestopaws.DTO.ProviderSignupForm;
import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.entity.Review;
import com.csc340.prestopaws.repository.OrderRepository;
import com.csc340.prestopaws.repository.ReviewRepository;
import com.csc340.prestopaws.service.ProviderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
@RequestMapping("/providers")
public class ProviderMvcController {

    static final String PROVIDER_SESSION_KEY = "providerId";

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
    public String createForm() {
        return "redirect:/providers/signup";
    }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("providerForm", new ProviderSignupForm());
        return "Provider/signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("providerForm") ProviderSignupForm form,
            BindingResult result, HttpSession session, Model model) {
        if (form.getPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
        }
        if (result.getFieldErrors("email").isEmpty() && providerService.emailExists(form.getEmail())) {
            result.rejectValue("email", "duplicate", "An account already uses this email.");
        }
        if (result.hasErrors()) {
            model.addAttribute("errors", result);
            return "Provider/signup";
        }

        Provider provider = new Provider();
        provider.setName(form.getName().trim());
        provider.setEmail(form.getEmail().trim());
        provider.setPassword(form.getPassword());
        try {
            Provider savedProvider = providerService.createProvider(provider);
            session.setAttribute(PROVIDER_SESSION_KEY, savedProvider.getId());
            return "redirect:/providers/" + savedProvider.getId();
        } catch (ResponseStatusException exception) {
            if (exception.getStatusCode().value() != HttpStatus.CONFLICT.value()) {
                throw exception;
            }
            result.rejectValue("email", "duplicate", "An account already uses this email.");
            model.addAttribute("errors", result);
            return "Provider/signup";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "Provider/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password,
            HttpSession session, Model model) {
        Provider provider = providerService.authenticate(email.trim(), password);
        if (provider == null) {
            model.addAttribute("errorMessage", "Email or password is incorrect.");
            return "Provider/login";
        }
        session.setAttribute(PROVIDER_SESSION_KEY, provider.getId());
        return "redirect:/providers/" + provider.getId();
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute(PROVIDER_SESSION_KEY);
        return "redirect:/homePage";
    }

    private boolean ownsProvider(Long id, HttpSession session) {
        Object providerId = session.getAttribute(PROVIDER_SESSION_KEY);
        return providerId instanceof Long && providerId.equals(id);
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("provider") Provider provider,
            BindingResult result, HttpSession session, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("editing", false);
            model.addAttribute("errors", result);
            return "Provider/form";
        }
        Provider saved = providerService.createProvider(provider);
        session.setAttribute(PROVIDER_SESSION_KEY, saved.getId());
        return "redirect:/providers/" + saved.getId();
    }

    @GetMapping("/{id}")
    public String viewProfile(@PathVariable Long id, HttpSession session, Model model) {
        if (!ownsProvider(id, session)) {
            return "redirect:/providers/login";
        }
        try {
            Provider provider = providerService.getProviderById(id);
            model.addAttribute("provider", provider);

            List<Object[]> salesStats = orderRepository.findSalesStatsByProviderId(id);
            List<Review> recentReviews = reviewRepository.findRecentReviewsByProviderId(id);

            model.addAttribute("salesStats", salesStats);
            model.addAttribute("recentReviews", recentReviews);

            return "Provider/profile";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, HttpSession session, Model model) {
        if (!ownsProvider(id, session)) {
            return "redirect:/providers/login";
        }
        try {
            model.addAttribute("provider", providerService.getProviderById(id));
            model.addAttribute("editing", true);
            return "Provider/form";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
            @ModelAttribute("provider") Provider provider,
            BindingResult result, HttpSession session, Model model) {
        if (!ownsProvider(id, session)) {
            return "redirect:/providers/login";
        }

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
            return "Provider/form";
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
    public String delete(@PathVariable Long id, HttpSession session) {
        if (!ownsProvider(id, session)) {
            return "redirect:/providers/login";
        }
        try {
            providerService.deleteProvider(id);
            session.removeAttribute(PROVIDER_SESSION_KEY);
        } catch (ResponseStatusException e) {
            System.err.println("Delete provider " + id + " failed: " + e.getReason());
        }
        return "redirect:/homePage";
    }

    @GetMapping("/{id}/reviews")
    public String viewReviews(@PathVariable Long id, HttpSession session, Model model) {
        if (!ownsProvider(id, session)) {
            return "redirect:/providers/login";
        }
        try {
            Provider provider = providerService.getProviderById(id);
            model.addAttribute("provider", provider);

            List<Review> recentReviews = reviewRepository.findRecentReviewsByProviderId(id);
            model.addAttribute("recentReviews", recentReviews);

            return "Provider/reviews";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + id);
            return "error";
        }
    }

}