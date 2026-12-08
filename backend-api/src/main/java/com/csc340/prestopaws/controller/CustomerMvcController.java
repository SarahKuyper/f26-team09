package com.csc340.prestopaws.controller;

import com.csc340.prestopaws.DTO.BuyerProfileForm;
import com.csc340.prestopaws.DTO.CartLine;
import com.csc340.prestopaws.DTO.CheckoutForm;
import com.csc340.prestopaws.DTO.OrderItemRequest;
import com.csc340.prestopaws.DTO.OrderRequest;
import com.csc340.prestopaws.DTO.ReviewRequest;
import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.entity.Item;
import com.csc340.prestopaws.entity.Order;
import com.csc340.prestopaws.service.BuyerService;
import com.csc340.prestopaws.service.ItemService;
import com.csc340.prestopaws.service.OrderService;
import com.csc340.prestopaws.service.ReviewService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Controller
public class CustomerMvcController {

    static final String BUYER_SESSION_KEY = "customerId";
    private static final String CART_SESSION_KEY = "customerCart";

    private final BuyerService buyerService;
    private final ItemService itemService;
    private final OrderService orderService;
    private final ReviewService reviewService;

    public CustomerMvcController(BuyerService buyerService, ItemService itemService, OrderService orderService,
            ReviewService reviewService) {
        this.buyerService = buyerService;
        this.itemService = itemService;
        this.orderService = orderService;
        this.reviewService = reviewService;
    }

    @GetMapping("/signupPage")
    public String signupPage(Model model) {
        model.addAttribute("profileForm", new BuyerProfileForm());
        model.addAttribute("editing", false);
        return "Customer/signupPage";
    }

    @PostMapping("/signupPage")
    public String createProfile(@Valid @ModelAttribute("profileForm") BuyerProfileForm form,
            BindingResult result, HttpSession session, Model model) {
        if (form.getPassword() == null || form.getPassword().length() < 8) {
            result.rejectValue("password", "required", "Use a password with at least 8 characters.");
        } else if (!form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
        }
        if (result.getFieldErrors("email").isEmpty() && buyerService.emailExists(form.getEmail())) {
            result.rejectValue("email", "duplicate", "An account already uses this email.");
        }
        if (result.hasErrors()) {
            model.addAttribute("editing", false);
            addValidationErrors(result, model);
            return "Customer/signupPage";
        }

        Buyer buyer = new Buyer();
        copyProfile(form, buyer);
        buyer.setPassword(form.getPassword());
        Buyer savedBuyer = buyerService.createBuyer(buyer);
        session.setAttribute(BUYER_SESSION_KEY, savedBuyer.getId());
        return "redirect:/profilePage";
    }

    @GetMapping("/loginPage")
    public String loginPage(@RequestParam(required = false) String next, Model model) {
        model.addAttribute("next", safeNext(next));
        return "Customer/loginPage";
    }

    @PostMapping("/loginPage")
    public String login(@RequestParam String email, @RequestParam String password,
            @RequestParam(required = false) String next, HttpSession session, Model model) {
        Buyer buyer = buyerService.authenticate(email.trim(), password);
        if (buyer == null) {
            model.addAttribute("next", safeNext(next));
            model.addAttribute("errorMessage", "Email or password is incorrect.");
            return "Customer/loginPage";
        }
        session.setAttribute(BUYER_SESSION_KEY, buyer.getId());
        return "redirect:" + safeNext(next);
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute(BUYER_SESSION_KEY);
        return "redirect:/homePage";
    }

    @GetMapping("/profilePage")
    public String profilePage(@RequestParam(required = false) String updated, HttpSession session, Model model) {
        Buyer buyer = currentBuyer(session);
        if (buyer == null) {
            return "redirect:/loginPage?next=%2FprofilePage";
        }
        model.addAttribute("buyer", buyer);
        model.addAttribute("profileForm", toProfileForm(buyer));
        model.addAttribute("editing", true);
        model.addAttribute("profileUpdated", updated != null);
        model.addAttribute("cartCount", getCart(session).values().stream().mapToInt(Integer::intValue).sum());
        return "Customer/profilePage";
    }

    @PostMapping("/profilePage")
    public String updateProfile(@Valid @ModelAttribute("profileForm") BuyerProfileForm form,
            BindingResult result, HttpSession session, Model model) {
        Buyer buyer = currentBuyer(session);
        if (buyer == null) {
            return "redirect:/loginPage?next=%2FprofilePage";
        }
        if (result.getFieldErrors("email").isEmpty()
                && buyerService.emailExistsForOtherBuyer(form.getEmail(), buyer.getId())) {
            result.rejectValue("email", "duplicate", "An account already uses this email.");
        }
        if (result.hasErrors()) {
            model.addAttribute("buyer", buyer);
            model.addAttribute("editing", true);
            addValidationErrors(result, model);
            return "Customer/profilePage";
        }

        copyProfile(form, buyer);
        buyerService.updateBuyer(buyer);
        return "redirect:/profilePage?updated";
    }

    @GetMapping("/cartPage")
    public String cartPage(HttpSession session, Model model) {
        populateCartModel(session, model);
        return "Customer/cartPage";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Long itemId, @RequestParam(defaultValue = "1") Integer quantity,
            HttpSession session) {
        Item item = findItem(itemId);
        if (!isAvailable(item) || quantity == null || quantity < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This item is not available in that quantity.");
        }

        Map<String, Integer> cart = getCart(session);
        int newQuantity = cart.getOrDefault(itemId.toString(), 0) + quantity;
        if (newQuantity > item.getStockQuantity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Requested quantity exceeds available stock.");
        }
        cart.put(itemId.toString(), newQuantity);
        session.setAttribute(CART_SESSION_KEY, cart);
        return "redirect:/cartPage";
    }

    @PostMapping("/cart/update")
    public String updateCartItem(@RequestParam Long itemId, @RequestParam Integer quantity,
            HttpSession session, Model model) {
        Item item = findItem(itemId);
        if (quantity == null || quantity < 1 || !isAvailable(item) || quantity > item.getStockQuantity()) {
            populateCartModel(session, model);
            model.addAttribute("errorMessage", "Choose a quantity within the available stock.");
            return "Customer/cartPage";
        }
        Map<String, Integer> cart = getCart(session);
        cart.put(itemId.toString(), quantity);
        session.setAttribute(CART_SESSION_KEY, cart);
        return "redirect:/cartPage";
    }

    @PostMapping("/cart/remove")
    public String removeCartItem(@RequestParam Long itemId, HttpSession session) {
        Map<String, Integer> cart = getCart(session);
        cart.remove(itemId.toString());
        session.setAttribute(CART_SESSION_KEY, cart);
        return "redirect:/cartPage";
    }

    @PostMapping("/productPage/review")
    public String createReview(@RequestParam Long itemId, @RequestParam(required = false) Integer rating,
            @RequestParam(required = false) String comment, HttpSession session, RedirectAttributes redirectAttributes) {
        Buyer buyer = currentBuyer(session);
        if (buyer == null) {
            return "redirect:/loginPage?next=%2FproductPage%3Fid%3D" + itemId;
        }
        if (rating == null || rating < 1 || rating > 5 || comment == null || comment.isBlank()) {
            redirectAttributes.addFlashAttribute("reviewError", "Choose a rating and enter a review.");
            return "redirect:/productPage?id=" + itemId;
        }

        ReviewRequest request = new ReviewRequest();
        request.setBuyerId(buyer.getId());
        request.setItemId(itemId);
        request.setRating(rating);
        request.setComment(comment.trim());
        reviewService.createReview(request);
        redirectAttributes.addFlashAttribute("reviewMessage", "Thanks for sharing your review.");
        return "redirect:/productPage?id=" + itemId;
    }

    @GetMapping("/checkoutPage")
    public String checkoutPage(HttpSession session, Model model) {
        if (getCart(session).isEmpty()) {
            return "redirect:/cartPage";
        }
        if (currentBuyer(session) == null) {
            return "redirect:/loginPage?next=%2FcheckoutPage";
        }
        Buyer buyer = currentBuyer(session);
        model.addAttribute("checkoutForm", checkoutFormFor(buyer));
        populateCheckoutModel(session, model);
        return "Customer/checkoutPage";
    }

    @PostMapping("/checkoutPage")
    public String checkout(@Valid @ModelAttribute("checkoutForm") CheckoutForm form,
            BindingResult result, HttpSession session, Model model) {
        Buyer buyer = currentBuyer(session);
        if (buyer == null) {
            return "redirect:/loginPage?next=%2FcheckoutPage";
        }
        Map<String, Integer> cart = getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cartPage";
        }
        if (result.hasErrors()) {
            model.addAttribute("errorMessage", "Check the shipping and demo payment details and try again.");
            populateCheckoutModel(session, model);
            return "Customer/checkoutPage";
        }

        OrderRequest request = new OrderRequest();
        request.setBuyerId(buyer.getId());
        request.setShippingPrice(0.0);
        request.setShippingName(form.getName().trim());
        request.setShippingEmail(form.getEmail().trim());
        request.setShippingAddress(form.getAddress().trim());
        request.setShippingCity(form.getCity().trim());
        request.setShippingState(form.getState().trim());
        request.setShippingPostalCode(form.getZip().trim());

        List<OrderItemRequest> orderItems = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            Long itemId = Long.valueOf(entry.getKey());
            Item item = findItem(itemId);
            if (!isAvailable(item) || entry.getValue() > item.getStockQuantity()) {
                model.addAttribute("errorMessage", item.getName() + " no longer has the requested quantity available.");
                populateCheckoutModel(session, model);
                return "Customer/checkoutPage";
            }
            OrderItemRequest orderItem = new OrderItemRequest();
            orderItem.setItemId(itemId);
            orderItem.setQuantity(entry.getValue());
            orderItems.add(orderItem);
        }
        request.setOrderItems(orderItems);

        Order order = orderService.createOrder(request);
        session.removeAttribute(CART_SESSION_KEY);
        model.addAttribute("orderCreated", true);
        model.addAttribute("orderId", order.getId());
        model.addAttribute("checkoutForm", form);
        return "Customer/checkoutPage";
    }

    private void populateCartModel(HttpSession session, Model model) {
        List<CartLine> lines = cartLines(getCart(session));
        double subtotal = lines.stream().mapToDouble(CartLine::getLineTotal).sum();
        model.addAttribute("cartLines", lines);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("cartCount", lines.stream().mapToInt(CartLine::getQuantity).sum());
        model.addAttribute("buyer", currentBuyer(session));
    }

    private void addValidationErrors(BindingResult result, Model model) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError error : result.getFieldErrors()) {
            fieldErrors.putIfAbsent(error.getField(), error.getDefaultMessage());
        }
        List<String> validationErrors = result.getAllErrors().stream()
                .map(error -> error.getDefaultMessage())
                .filter(message -> message != null && !message.isBlank())
                .distinct()
                .toList();
        model.addAttribute("fieldErrors", fieldErrors);
        model.addAttribute("validationErrors", validationErrors);
        model.addAttribute("errorMessage", "Please correct these account details:");
    }

    private void populateCheckoutModel(HttpSession session, Model model) {
        populateCartModel(session, model);
    }

    private List<CartLine> cartLines(Map<String, Integer> cart) {
        List<CartLine> lines = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            Item item = findItem(Long.valueOf(entry.getKey()));
            lines.add(new CartLine(item, entry.getValue()));
        }
        return lines;
    }

    private Map<String, Integer> getCart(HttpSession session) {
        Object value = session.getAttribute(CART_SESSION_KEY);
        Map<String, Integer> cart = new LinkedHashMap<>();
        if (value instanceof Map<?, ?> storedCart) {
            for (Map.Entry<?, ?> entry : storedCart.entrySet()) {
                if (entry.getKey() instanceof String itemId && entry.getValue() instanceof Integer quantity
                        && quantity > 0) {
                    cart.put(itemId, quantity);
                }
            }
        }
        return cart;
    }

    private Item findItem(Long itemId) {
        return itemService.getAllItems().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    private boolean isAvailable(Item item) {
        return Boolean.TRUE.equals(item.getIsAvailable())
                && item.getStockQuantity() != null
                && item.getStockQuantity() > 0
                && item.getPrice() != null;
    }

    private Buyer currentBuyer(HttpSession session) {
        Object buyerId = session.getAttribute(BUYER_SESSION_KEY);
        if (!(buyerId instanceof Long id)) {
            return null;
        }
        try {
            return buyerService.getBuyerById(id);
        } catch (ResponseStatusException exception) {
            session.removeAttribute(BUYER_SESSION_KEY);
            return null;
        }
    }

    private String safeNext(String next) {
        return next != null && next.startsWith("/") && !next.startsWith("//") ? next : "/profilePage";
    }

    private BuyerProfileForm toProfileForm(Buyer buyer) {
        BuyerProfileForm form = new BuyerProfileForm();
        form.setName(buyer.getName());
        form.setEmail(buyer.getEmail());
        form.setPhoneNumber(buyer.getPhoneNumber());
        form.setShippingAddress(buyer.getShippingAddress());
        form.setShippingCity(buyer.getShippingCity());
        form.setShippingState(buyer.getShippingState());
        form.setShippingPostalCode(buyer.getShippingPostalCode());
        return form;
    }

    private void copyProfile(BuyerProfileForm form, Buyer buyer) {
        buyer.setName(form.getName().trim());
        buyer.setEmail(form.getEmail().trim());
        buyer.setPhoneNumber(blankToNull(form.getPhoneNumber()));
        buyer.setShippingAddress(blankToNull(form.getShippingAddress()));
        buyer.setShippingCity(blankToNull(form.getShippingCity()));
        buyer.setShippingState(blankToNull(form.getShippingState()));
        buyer.setShippingPostalCode(blankToNull(form.getShippingPostalCode()));
    }

    private CheckoutForm checkoutFormFor(Buyer buyer) {
        CheckoutForm form = new CheckoutForm();
        form.setName(buyer.getName());
        form.setEmail(buyer.getEmail());
        form.setAddress(buyer.getShippingAddress());
        form.setCity(buyer.getShippingCity());
        form.setState(buyer.getShippingState());
        form.setZip(buyer.getShippingPostalCode());
        return form;
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
