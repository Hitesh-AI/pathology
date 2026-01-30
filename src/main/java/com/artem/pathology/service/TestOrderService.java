package com.artem.pathology.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.artem.pathology.dto.request.CreateOrderRequest;
import com.artem.pathology.dto.response.OrderResponse;
import com.artem.pathology.entity.PathologyTest;
import com.artem.pathology.entity.TestOrder;
import com.artem.pathology.exception.ResourceNotFoundException;
import com.artem.pathology.mapper.OrderMapper;
import com.artem.pathology.repository.PathologyTestRepository;
import com.artem.pathology.repository.TestOrderRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TestOrderService {

    private final TestOrderRepository testOrderRepository;
    private final PathologyTestRepository pathologyTestRepository;
    private final OrderMapper orderMapper;

    public TestOrderService(TestOrderRepository testOrderRepository, PathologyTestRepository pathologyTestRepository,
            OrderMapper orderMapper) {
        this.testOrderRepository = testOrderRepository;
        this.pathologyTestRepository = pathologyTestRepository;
        this.orderMapper = orderMapper;
    }

    /**
     * Creates a new test order based on the provided request data.
     *
     * @param createOrderRequest the request containing order details
     * @return the created order as a response DTO
     */
    public OrderResponse createOrder(CreateOrderRequest createOrderRequest) {
        PathologyTest pathologyTest = pathologyTestRepository.findById(createOrderRequest.getTestId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pathology test not found with id: " + createOrderRequest.getTestId()));

        TestOrder order = orderMapper.toEntity(createOrderRequest, pathologyTest);
        TestOrder savedOrder = testOrderRepository.save(order);
        OrderResponse orderResponse = orderMapper.toDto(savedOrder);

        log.info("Order created successfully with id: {}", savedOrder.getId());
        return orderResponse;
    }

    /**
     * Retrieves all test orders created for the current day.
     *
     * @return list of today's order responses
     */
    public List<OrderResponse> todayOrders() {
        List<TestOrder> orders = testOrderRepository.findByOrderDate(LocalDate.now());

        log.info("Found {} orders for today", orders.size());
        return orders.stream().map(orderMapper::toDto).toList();
    }
}
