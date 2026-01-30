package com.artem.pathology.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.artem.pathology.entity.TestOrder;

@Repository
public interface TestOrderRepository
        extends JpaRepository<TestOrder, Long> {

    List<TestOrder> findByOrderDate(LocalDate date);
}
