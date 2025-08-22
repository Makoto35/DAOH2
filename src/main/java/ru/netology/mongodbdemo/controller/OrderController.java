package ru.netology.mongodbdemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.mongodbdemo.repository.OrderRepository;

import java.util.List;

@RestController
public class OrderController {
    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/products/fetch-product")
    public ResponseEntity<List<String>> getProductName(@RequestParam String name) {
        List<String> products = orderRepository.getProductName(name);
        return ResponseEntity.ok(products);
    }
}