package com.artem.pathology.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.artem.pathology.entity.TestResult;

@Repository
public interface TestResultRepository
        extends JpaRepository<TestResult, Long> {

    Optional<TestResult> findByOrderId(Long orderId);
}
