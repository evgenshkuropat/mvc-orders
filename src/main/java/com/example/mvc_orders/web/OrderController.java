package com.example.mvc_orders.web;

import com.example.mvc_orders.dto.NewOrderRequest;
import com.example.mvc_orders.model.Order;
import com.example.mvc_orders.repo.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    // отримання конкретного замовлення
    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found")
        );
    }

    // отримання всіх замовлень
    @GetMapping
    public List<Order> getAll() {
        return repo.findAll();
    }

    // додавання нового замовлення
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestBody @Valid NewOrderRequest request) {
        return repo.save(request.getProducts());
    }
}