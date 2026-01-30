package com.artem.pathology.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.artem.pathology.dto.request.ResultEntryRequest;
import com.artem.pathology.dto.response.ResultResponse;
import com.artem.pathology.service.TestResultService;

@RestController
@RequestMapping("/api/results")
public class TestResultController {

    private final TestResultService testResultService;

    public TestResultController(TestResultService testResultService) {
        this.testResultService = testResultService;
    }

    @PostMapping
    public ResponseEntity<ResultResponse> enterResult(@RequestBody ResultEntryRequest resultEntryRequest) {
        return ResponseEntity.ok(testResultService.enterResult(resultEntryRequest));
    }
}
