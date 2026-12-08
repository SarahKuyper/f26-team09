package com.csc340.prestopaws.service;

import com.csc340.prestopaws.DTO.ReviewRequest;
import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.entity.Item;
import com.csc340.prestopaws.entity.Provider;
import com.csc340.prestopaws.entity.Review;
import com.csc340.prestopaws.repository.BuyerRepository;
import com.csc340.prestopaws.repository.ItemRepository;
import com.csc340.prestopaws.repository.OrderRepository;
import com.csc340.prestopaws.repository.ProviderRepository;
import com.csc340.prestopaws.repository.ReviewRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ReviewServiceTest {

    private final ReviewRepository reviewRepository = mock(ReviewRepository.class);
    private final BuyerRepository buyerRepository = mock(BuyerRepository.class);
    private final ItemRepository itemRepository = mock(ItemRepository.class);
    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final ProviderRepository providerRepository = mock(ProviderRepository.class);
    private final ReviewService reviewService = new ReviewService(reviewRepository, buyerRepository,
            itemRepository, orderRepository, providerRepository);

    private Buyer buyer;
    private Item item;

    @BeforeEach
    void setUp() {
        buyer = new Buyer();
        buyer.setId(3L);
        item = new Item();
        item.setId(7L);
        when(buyerRepository.findById(3L)).thenReturn(Optional.of(buyer));
        when(itemRepository.findById(7L)).thenReturn(Optional.of(item));
    }

    @Test
    void rejectsReviewFromCustomerWhoDidNotPurchaseItem() {
        when(orderRepository.existsPurchaseByBuyerAndItem(3L, 7L)).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> reviewService.createReview(reviewRequest()));

        verify(reviewRepository, never()).save(any(Review.class));
    }

    @Test
    void savesReviewForPurchasedItem() {
        Provider provider = new Provider();
        item.setProvider(provider);
        when(orderRepository.existsPurchaseByBuyerAndItem(3L, 7L)).thenReturn(true);
        when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Review review = reviewService.createReview(reviewRequest());

        assertEquals(5, review.getRating());
        assertEquals("Great item", review.getComment());
        assertEquals(buyer, review.getBuyer());
        assertEquals(item, review.getItem());
        verify(reviewRepository).save(review);
    }

    private ReviewRequest reviewRequest() {
        ReviewRequest request = new ReviewRequest();
        request.setBuyerId(buyer.getId());
        request.setItemId(item.getId());
        request.setRating(5);
        request.setComment("Great item");
        return request;
    }
}
