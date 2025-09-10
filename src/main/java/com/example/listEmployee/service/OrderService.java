package com.example.listEmployee.service;

import com.example.listEmployee.model.Order;
import com.example.listEmployee.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public Order createOrder(Order order) {
        return orderRepository.save(order);

    }

    public void deleteOrder(long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Заказ не найден");
        }
        orderRepository.deleteById(id);
    }

    public Order getOrderById(long id) {
        return orderRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Заказ не найден"+ id));
    }

    public Order updateOrder(long id, Order orderUpdate) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заказ с" + id + " не найден"));
        order.setProduct(orderUpdate.getProduct());
        order.setStatus(orderUpdate.getStatus());
        return orderRepository.save(order);
    }
}
