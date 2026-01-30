package com.artem.pathology.mapper;

import org.springframework.stereotype.Component;

import com.artem.pathology.dto.request.CreateTestRequest;
import com.artem.pathology.dto.response.TestResponse;
import com.artem.pathology.entity.PathologyTest;

@Component
public class PathologyTestMapper {

    // Convert CreateTestRequest DTO to PathologyTest entity
    public PathologyTest toEntity(CreateTestRequest dto) {
        PathologyTest test = new PathologyTest();
        test.setTestName(dto.getTestName());
        test.setTestCode(dto.getTestCode());
        test.setSampleType(dto.getSampleType());
        test.setNormalRange(dto.getNormalRange());
        test.setPrice(dto.getPrice());
        return test;
    }

    // Convert PathologyTest entity to TestResponse DTO
    public TestResponse toDto(PathologyTest entity) {
        TestResponse response = new TestResponse();
        response.setId(entity.getId());
        response.setTestName(entity.getTestName());
        response.setTestCode(entity.getTestCode());
        response.setSampleType(entity.getSampleType());
        response.setNormalRange(entity.getNormalRange());
        response.setPrice(entity.getPrice());
        return response;
    }
}
