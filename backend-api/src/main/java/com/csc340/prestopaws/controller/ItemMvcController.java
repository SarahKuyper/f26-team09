package com.csc340.prestopaws.controller;

import com.csc340.prestopaws.DTO.ItemRequest;
import com.csc340.prestopaws.entity.Item;
import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.entity.Review;
import com.csc340.prestopaws.repository.ItemRepository;
import com.csc340.prestopaws.repository.ReviewRepository;
import com.csc340.prestopaws.service.ItemService;
import com.csc340.prestopaws.service.ProviderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/providers/{providerId}/items")
public class ItemMvcController {

    private final ItemService itemService;
    private final ProviderService providerService;
    private final ReviewRepository reviewRepository;
    private final ItemRepository itemRepository;

    public ItemMvcController(ItemService itemService, ProviderService providerService,
            ReviewRepository reviewRepository, ItemRepository itemRepository) {
        this.itemService = itemService;
        this.providerService = providerService;
        this.reviewRepository = reviewRepository;
        this.itemRepository = itemRepository;
    }

    private boolean ownsProvider(Long providerId, HttpSession session) {
        Object signedInProviderId = session.getAttribute(ProviderMvcController.PROVIDER_SESSION_KEY);
        return signedInProviderId instanceof Long && signedInProviderId.equals(providerId);
    }

    @GetMapping
    public String list(@PathVariable Long providerId, HttpSession session, Model model) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }
        Provider provider;
        try {
            provider = providerService.getProviderById(providerId);
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + providerId);
            return "error";
        }
        model.addAttribute("provider", provider);
        model.addAttribute("items", itemService.getItemsByProviderId(providerId));
        return "item/list";
    }

    @GetMapping("/new")
    public String createForm(@PathVariable Long providerId, HttpSession session, Model model) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }
        try {
            providerService.getProviderById(providerId);
        } catch (ResponseStatusException e) {
            model.addAttribute("message", "No provider with id " + providerId);
            return "error";
        }

        ItemRequest itemRequest = new ItemRequest();
        itemRequest.setProviderId(providerId);
        itemRequest.setIsAvailable(true);

        model.addAttribute("item", itemRequest);
        model.addAttribute("providerId", providerId);
        return "item/form";
    }

    @PostMapping
    public String create(@PathVariable Long providerId,
            @Valid @ModelAttribute("item") ItemRequest itemRequest,
            BindingResult result, HttpSession session, Model model) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }

        itemRequest.setProviderId(providerId);

        if (result.hasErrors()) {
            model.addAttribute("providerId", providerId);
            model.addAttribute("errors", result);
            return "item/form";
        }

        if (itemRequest.getImageUrl() == null || itemRequest.getImageUrl().trim().isEmpty()) {
            itemRequest.setImageUrl("/Images/NoImage.jpg");
        }

        try {
            itemService.createItem(itemRequest);
            return "redirect:/providers/" + providerId + "/items";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", e.getReason());
            return "error";
        }
    }

    @GetMapping("/{itemId}/edit")
    public String editForm(@PathVariable Long providerId, @PathVariable Long itemId,
            HttpSession session, Model model) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }
        try {
            Provider provider = providerService.getProviderById(providerId);
            Item item = itemService.getItemById(itemId);

            if (!item.getProvider().getId().equals(provider.getId())) {
                model.addAttribute("message", "Item does not belong to the specified provider");
                return "error";
            }

            ItemRequest itemRequest = new ItemRequest();
            itemRequest.setName(item.getName());
            itemRequest.setDescription(item.getDescription());
            itemRequest.setPrice(item.getPrice());
            itemRequest.setStockQuantity(item.getStockQuantity());
            itemRequest.setCategory(item.getCategory());
            itemRequest.setIsAvailable(item.getIsAvailable());
            itemRequest.setImageUrl(item.getImageUrl());
            itemRequest.setProviderId(providerId);

            model.addAttribute("item", itemRequest);
            model.addAttribute("providerId", providerId);
            model.addAttribute("itemId", itemId);
            
            // Fetch the reviews and pass them to the template
            model.addAttribute("reviews", reviewRepository.findByItemId(itemId)); 

            return "item/form";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", e.getReason());
            return "error";
        }
    }

    @PostMapping("/{itemId}/edit")
    public String update(@PathVariable Long providerId, @PathVariable Long itemId,
            @Valid @ModelAttribute("item") ItemRequest itemRequest,
            BindingResult result, HttpSession session, Model model) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }

        itemRequest.setProviderId(providerId);

        if (result.hasErrors()) {
            model.addAttribute("providerId", providerId);
            model.addAttribute("itemId", itemId);
            model.addAttribute("errors", result);
            // If there are errors, we need to re-add the reviews so the page doesn't break
            model.addAttribute("reviews", reviewRepository.findByItemId(itemId)); 
            return "item/form"; 
        }

        try {
            itemService.updateItem(itemId, itemRequest);
            return "redirect:/providers/" + providerId + "/items";
        } catch (ResponseStatusException e) {
            model.addAttribute("message", e.getReason());
            return "error";
        }
    }

    // The correct PostMapping for submitting a reply
    @PostMapping("/{itemId}/reviews/{reviewId}/reply")
    public String submitReviewReply(@PathVariable Long providerId,
                                    @PathVariable Long itemId,
                                    @PathVariable Long reviewId,
                                    @RequestParam String replyText,
                                    HttpSession session) {
        if (!ownsProvider(providerId, session)) {
            return "redirect:/providers/login";
        }

        Review review = reviewRepository.findById(reviewId).orElseThrow();

        if (review.getItem().getId().equals(itemId)) {
            review.setProviderReply(replyText);
            reviewRepository.save(review);
        }

        // Redirect back to the edit page, anchoring to the review
        return "redirect:/providers/" + providerId + "/items/" + itemId + "/edit#review-" + reviewId;
    }
}