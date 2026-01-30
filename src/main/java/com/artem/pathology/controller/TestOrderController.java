package com.artem.pathology.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.artem.pathology.dto.request.CreateOrderRequest;
import com.artem.pathology.dto.response.OrderResponse;
import com.artem.pathology.service.TestOrderService;

@RestController
@RequestMapping("/api/orders")
public class TestOrderController {

    private final TestOrderService testOrderService;

    public TestOrderController(TestOrderService testOrderService) {
        this.testOrderService = testOrderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest createOrderRequest) {
        return ResponseEntity.ok(testOrderService.createOrder(createOrderRequest));
    }

    @GetMapping("/today")
    public ResponseEntity<List<OrderResponse>> today() {
        return ResponseEntity.ok(testOrderService.todayOrders());
    }
}
