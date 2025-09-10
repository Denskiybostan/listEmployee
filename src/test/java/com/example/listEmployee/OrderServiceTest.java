package com.example.listEmployee;

import com.example.listEmployee.model.Order;
import com.example.listEmployee.model.User;
import com.example.listEmployee.repository.OrderRepository;
import com.example.listEmployee.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.example.listEmployee.model.Status;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private Order order;
    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        user.setName("Deniz");
        user.setMail("deniz@example.com");

        order = new Order();
        order.setId(1L);
        order.setProduct("Laptop");
        order.setOrderAmount(1000);
        order.setStatus(Status.PRESENCE);
        order.setUser(user);
    }

    @Test
    void createOrder_ShouldReturnSavedOrder() {
        when(orderRepository.save(order)).thenReturn(order);
        Order savedOrder = orderService.createOrder(order);
        assertNotNull(savedOrder);
        assertEquals("Laptop", savedOrder.getProduct());
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void getOrderById_ShouldReturnOrder() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        Order foundOrder = orderService.getOrderById(1L);
        assertNotNull(foundOrder);
        assertEquals(1L, foundOrder.getId());
    }

    @Test
    void getOrderById_ShouldThrowException_WhenNotFound() {
        when(orderRepository.findById(2L)).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> orderService.getOrderById(2L));
        assertEquals("Заказ не найден2", exception.getMessage());
    }

    @Test
    void updateOrder_ShouldReturnUpdatedOrder() {
        Order update = new Order();
        update.setProduct("Tablet");
        update.setStatus(Status.PRESENCE);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArguments()[0]);

        Order updatedOrder = orderService.updateOrder(1L, update);
        assertEquals("Tablet", updatedOrder.getProduct());
        assertEquals(Status.PRESENCE, updatedOrder.getStatus());
        verify(orderRepository).save(order);
    }

    @Test
    void deleteOrder_ShouldCallDelete() {
        when(orderRepository.existsById(1L)).thenReturn(true);
        orderService.deleteOrder(1L);
        verify(orderRepository).deleteById(1L);
    }

    @Test
    void deleteOrder_ShouldThrowException_WhenNotFound() {
        when(orderRepository.existsById(2L)).thenReturn(false);
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> orderService.deleteOrder(2L));
        assertEquals("Заказ не найден", exception.getMessage());
    }
}
