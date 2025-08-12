package com.example.mvc_orders.repo;

import com.example.mvc_orders.model.Order;
import com.example.mvc_orders.model.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {

    private final Map<Long, Order> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    // отримання замовлення по id
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    // отримання всіх замовлень
    public List<Order> findAll() {
        return new ArrayList<>(storage.values());
    }

    // додавання замовлення (id та creationDate виставляємо самі, totalCost рахуємо)
    public Order save(List<Product> products) {
        long id = idGen.getAndIncrement();
        LocalDateTime now = LocalDateTime.now();
        BigDecimal total = products.stream()
                .map(Product::getCost)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order(id, now, total, products);
        storage.put(id, order);
        return order;
    }
}