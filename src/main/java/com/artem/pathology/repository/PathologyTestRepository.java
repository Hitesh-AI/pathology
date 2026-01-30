package com.artem.pathology.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.artem.pathology.entity.PathologyTest;

@Repository
public interface PathologyTestRepository
        extends JpaRepository<PathologyTest, Long> {

    List<PathologyTest> findByTestNameContainingIgnoreCase(String name);
}
