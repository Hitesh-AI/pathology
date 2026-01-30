package com.artem.pathology.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.artem.pathology.dto.request.ResultEntryRequest;
import com.artem.pathology.dto.response.ResultResponse;
import com.artem.pathology.entity.TestOrder;
import com.artem.pathology.entity.TestResult;

@Component
public class TestResultMapper {

    // Convert ResultEntryRequest DTO to TestResult entity
    public TestResult toEntity(ResultEntryRequest request, TestOrder order) {
        TestResult result = new TestResult();
        result.setOrder(order);
        result.setResultValue(request.getResultValue());
        result.setTechnicianNotes(request.getTechnicianNotes());
        result.setCompletedAt(LocalDateTime.now());
        return result;
    }

    // Convert TestResult entity to ResultResponse DTO
    public ResultResponse toDto(TestResult result, TestOrder order) {
        ResultResponse response = new ResultResponse();
        response.setResultId(result.getId());
        response.setOrderNumber(order.getOrderNumber());
        response.setResultValue(result.getResultValue());
        response.setTechnicianNotes(result.getTechnicianNotes());
        response.setCompletedAt(result.getCompletedAt());
        return response;
    }
}
