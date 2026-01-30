package com.artem.pathology.service;

import org.springframework.stereotype.Service;

import com.artem.pathology.dto.request.ResultEntryRequest;
import com.artem.pathology.dto.response.ResultResponse;
import com.artem.pathology.entity.TestOrder;
import com.artem.pathology.entity.TestResult;
import com.artem.pathology.enums.OrderStatus;
import com.artem.pathology.exception.ResourceNotFoundException;
import com.artem.pathology.mapper.TestResultMapper;
import com.artem.pathology.repository.TestOrderRepository;
import com.artem.pathology.repository.TestResultRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TestResultService {

    private final TestResultRepository testResultRepository;
    private final TestOrderRepository testOrderRepository;
    private final TestResultMapper testResultMapper;

    public TestResultService(TestResultRepository testResultRepository, TestOrderRepository testOrderRepository,
            TestResultMapper testResultMapper) {
        this.testResultRepository = testResultRepository;
        this.testOrderRepository = testOrderRepository;
        this.testResultMapper = testResultMapper;
    }

    /**
     * Enters the result for a given test order and updates its status to COMPLETED.
     *
     * @param resultEntryRequest the request containing result and order details
     * @return the response DTO for the saved result
     */
    public ResultResponse enterResult(ResultEntryRequest resultEntryRequest) {
        TestOrder order = testOrderRepository.findById(resultEntryRequest.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Test order not found with id: " + resultEntryRequest.getOrderId()));

        TestResult result = testResultMapper.toEntity(resultEntryRequest, order);

        order.setStatus(OrderStatus.COMPLETED);
        TestOrder savTestOrder = testOrderRepository.save(order);
        TestResult savedResult = testResultRepository.save(result);
        ResultResponse resultResponse = testResultMapper.toDto(savedResult, savTestOrder);

        log.info("Result entered successfully for orderId: {}, resultId: {}",
                savTestOrder.getId(), savedResult.getId());
        return resultResponse;
    }
}
