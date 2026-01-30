package com.artem.pathology.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.artem.pathology.dto.request.CreateTestRequest;
import com.artem.pathology.dto.response.TestResponse;
import com.artem.pathology.entity.PathologyTest;
import com.artem.pathology.exception.ResourceNotFoundException;
import com.artem.pathology.mapper.PathologyTestMapper;
import com.artem.pathology.repository.PathologyTestRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PathologyTestService {

    private final PathologyTestRepository pathologyTestRepository;
    private final PathologyTestMapper pathologyTestMapper;

    public PathologyTestService(PathologyTestRepository pathologyTestRepository,
            PathologyTestMapper pathologyTestMapper) {
        this.pathologyTestRepository = pathologyTestRepository;
        this.pathologyTestMapper = pathologyTestMapper;
    }

    /**
     * Creates a new pathology test based on the provided request data.
     *
     * @param createTestRequest the request containing test details
     * @return the created test as a response DTO
     */
    public TestResponse createPathologyTest(CreateTestRequest createTestRequest) {
        PathologyTest pathologyTest = pathologyTestMapper.toEntity(createTestRequest);

        PathologyTest savedPathologyTest = pathologyTestRepository.save(pathologyTest);
        log.info("Pathology test created successfully with id: {}", savedPathologyTest.getId());
        return pathologyTestMapper.toDto(savedPathologyTest);
    }

    /**
     * Searches for pathology tests by name. If name is null or blank, returns all
     * tests.
     *
     * @param name the name filter for searching tests
     * @return list of matching pathology tests
     */
    public List<TestResponse> search(String name) {
        log.debug("Searching pathology tests with name filter: {}", name);

        List<PathologyTest> tests = (name == null || name.isBlank())
                ? pathologyTestRepository.findAll()
                : pathologyTestRepository.findByTestNameContainingIgnoreCase(name);

        if (tests.isEmpty()) {
            log.warn("No pathology tests found for name: {}", name);
            throw new ResourceNotFoundException("No pathology tests found");
        }

        log.info("Found {} pathology tests", tests.size());
        return tests.stream().map(pathologyTestMapper::toDto).toList();
    }
}
