package com.artem.pathology.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.artem.pathology.dto.request.CreateOrderRequest;
import com.artem.pathology.dto.response.OrderResponse;
import com.artem.pathology.entity.PathologyTest;
import com.artem.pathology.entity.TestOrder;
import com.artem.pathology.enums.OrderStatus;

@Component
public class OrderMapper {

    // Convert CreateOrderRequest DTO to TestOrder entity
    public TestOrder toEntity(CreateOrderRequest dto, PathologyTest test) {
        TestOrder order = new TestOrder();
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        order.setPatientName(dto.getPatientName());
        order.setPhone(dto.getPhone());
        order.setOrderDate(LocalDate.now());
        order.setTest(test);
        order.setStatus(OrderStatus.PENDING);
        return order;
    }

    // Convert TestOrder entity to OrderResponse DTO
    public OrderResponse toDto(TestOrder order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setOrderNumber(order.getOrderNumber());
        response.setStatus(order.getStatus().name());
        response.setPatientName(order.getPatientName());
        response.setPhone(order.getPhone());
        response.setTestName(order.getTest().getTestName());
        return response;
    }
}
