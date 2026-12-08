package com.csc340.prestopaws.controller;

import com.csc340.prestopaws.entity.Item;
import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.service.BuyerService;
import com.csc340.prestopaws.service.ReviewService;
import com.csc340.prestopaws.service.ItemService;
import com.csc340.prestopaws.service.OrderService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Locale;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.view.freemarker.FreeMarkerViewResolver;

@Controller
public class UIController {

    private final ItemService itemService;
    private final ReviewService reviewService;
    private final BuyerService buyerService;
    private final OrderService orderService;

    public UIController(ItemService itemService, ReviewService reviewService,
            BuyerService buyerService, OrderService orderService) {
        this.itemService = itemService;
        this.reviewService = reviewService;
        this.buyerService = buyerService;
        this.orderService = orderService;
    }

    @GetMapping("/homePage")
    public String homePage(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            Model model, HttpSession session) {
        String normalizedSearch = search == null ? "" : search.trim().toLowerCase(Locale.ROOT);
        String normalizedCategory = category == null ? "" : category.trim();

        List<Item> items = itemService.getAllItems().stream()
                .filter(item -> normalizedCategory.isEmpty()
                        || (item.getCategory() != null
                                && item.getCategory().equalsIgnoreCase(normalizedCategory)))
                .filter(item -> normalizedSearch.isEmpty()
                        || containsIgnoreCase(item.getName(), normalizedSearch)
                        || containsIgnoreCase(item.getCategory(), normalizedSearch)
                        || containsIgnoreCase(item.getDescription(), normalizedSearch))
                .toList();

        model.addAttribute("items", items);
        model.addAttribute("search", search == null ? "" : search);
        model.addAttribute("selectedCategory", normalizedCategory);
        model.addAttribute("resultCount", items.size());
        model.addAttribute("buyer", currentBuyer(session));
        model.addAttribute("cartCount", cartCount(session));
        return "Customer/homePage";
    }

    @GetMapping("/productPage")
    public String productPage(@RequestParam Long id, Model model, HttpSession session) {
        Item item = itemService.getAllItems().stream()
                .filter(candidate -> candidate.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));

        model.addAttribute("product", item);
        model.addAttribute("reviews", reviewService.getReviewsForItem(id));
        Buyer buyer = currentBuyer(session);
        model.addAttribute("buyer", buyer);
        model.addAttribute("cartCount", cartCount(session));
        model.addAttribute("canReview", buyer != null && orderService.hasPurchasedItem(buyer.getId(), id));
        return "Customer/productPage";
    }

    private Buyer currentBuyer(HttpSession session) {
        Object buyerId = session.getAttribute(CustomerMvcController.BUYER_SESSION_KEY);
        if (!(buyerId instanceof Long id)) {
            return null;
        }
        try {
            return buyerService.getBuyerById(id);
        } catch (ResponseStatusException exception) {
            session.removeAttribute(CustomerMvcController.BUYER_SESSION_KEY);
            return null;
        }
    }

    private int cartCount(HttpSession session) {
        Object value = session.getAttribute("customerCart");
        if (!(value instanceof java.util.Map<?, ?> cart)) {
            return 0;
        }
        return cart.values().stream()
                .filter(Integer.class::isInstance)
                .map(Integer.class::cast)
                .filter(quantity -> quantity > 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    private boolean containsIgnoreCase(String value, String search) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(search);
    }

    @Bean
    @Order(0)
    public FreeMarkerViewResolver customerFtlhViewResolver() {
        FreeMarkerViewResolver resolver = new FreeMarkerViewResolver();
        resolver.setSuffix(".ftlh");
        resolver.setViewNames("Customer/*");
        resolver.setCache(false);
        return resolver;
    }

}
