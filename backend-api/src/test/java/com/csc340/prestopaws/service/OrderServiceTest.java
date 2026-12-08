package com.csc340.prestopaws.service;

import com.csc340.prestopaws.DTO.OrderItemRequest;
import com.csc340.prestopaws.DTO.OrderRequest;
import com.csc340.prestopaws.entity.Buyer;
import com.csc340.prestopaws.entity.Item;
import com.csc340.prestopaws.entity.Order;
import com.csc340.prestopaws.repository.BuyerRepository;
import com.csc340.prestopaws.repository.ItemRepository;
import com.csc340.prestopaws.repository.OrderRepository;
import java.util.List;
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

class OrderServiceTest {

    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final BuyerRepository buyerRepository = mock(BuyerRepository.class);
    private final ItemRepository itemRepository = mock(ItemRepository.class);
    private final OrderService orderService =
            new OrderService(orderRepository, buyerRepository, itemRepository);

    private Buyer buyer;
    private Item item;

    @BeforeEach
    void setUp() {
        buyer = new Buyer();
        buyer.setId(3L);

        item = new Item();
        item.setId(7L);
        item.setPrice(12.5);
        item.setIsAvailable(true);
        item.setStockQuantity(5);

        when(buyerRepository.findById(3L)).thenReturn(Optional.of(buyer));
        when(itemRepository.findById(7L)).thenReturn(Optional.of(item));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void createsOrderWithShippingDetailsAndDecrementsStock() {
        OrderRequest request = orderRequest(2);
        request.setShippingName("Jordan Ellis");
        request.setShippingEmail("jordan@example.com");
        request.setShippingAddress("42 Maple Street");
        request.setShippingCity("Raleigh");
        request.setShippingState("NC");
        request.setShippingPostalCode("27601");

        Order order = orderService.createOrder(request);

        assertEquals(25.0, order.getSubtotal());
        assertEquals(25.0, order.getTotal());
        assertEquals("Jordan Ellis", order.getShippingName());
        assertEquals("jordan@example.com", order.getShippingEmail());
        assertEquals("42 Maple Street", order.getShippingAddress());
        assertEquals(3, item.getStockQuantity());
        verify(itemRepository).save(item);
        verify(orderRepository).save(order);
    }

    @Test
    void rejectsQuantityAboveStockWithoutSavingAnOrder() {
        assertThrows(ResponseStatusException.class, () -> orderService.createOrder(orderRequest(6)));

        assertEquals(5, item.getStockQuantity());
        verify(itemRepository, never()).save(item);
        verify(orderRepository, never()).save(any(Order.class));
    }

    private OrderRequest orderRequest(int quantity) {
        OrderItemRequest orderItem = new OrderItemRequest();
        orderItem.setItemId(item.getId());
        orderItem.setQuantity(quantity);

        OrderRequest request = new OrderRequest();
        request.setBuyerId(buyer.getId());
        request.setShippingPrice(0.0);
        request.setOrderItems(List.of(orderItem));
        return request;
    }
}
