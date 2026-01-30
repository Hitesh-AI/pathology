package com.artem.pathology.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.artem.pathology.dto.request.CreateTestRequest;
import com.artem.pathology.dto.response.TestResponse;
import com.artem.pathology.service.PathologyTestService;

@RestController
@RequestMapping("/api/tests")
public class PathologyTestController {

    private final PathologyTestService pathologyTestService;

    public PathologyTestController(PathologyTestService pathologyTestService) {
        this.pathologyTestService = pathologyTestService;
    }

    @PostMapping
    public ResponseEntity<TestResponse> createPathologyTest(@RequestBody CreateTestRequest createTestRequest) {
        return ResponseEntity.ok(pathologyTestService.createPathologyTest(createTestRequest));
    }

    @GetMapping
    public ResponseEntity<List<TestResponse>> list(
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(pathologyTestService.search(search));
    }
}
