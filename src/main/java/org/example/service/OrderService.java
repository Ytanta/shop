package org.example.service;

import org.example.model.Order;
import org.example.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(Order order) {
        order.setOrderDate(Instant.now());
        double total = order.getProducts().stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantityInStock())
                .sum();
        order.setTotalPrice(total);
        order.setOrderStatus("PLACED");
        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Заказ с id=" + id + " не найден"));
    }
}