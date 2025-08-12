package com.example.mvc_orders.dto;

import com.example.mvc_orders.model.Product;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class NewOrderRequest {
    @NotEmpty
    @Valid
    private List<Product> products;

    public NewOrderRequest() {}

    public NewOrderRequest(List<Product> products) {
        this.products = products;
    }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}