package com.artem.pathology.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TestResponse {

    private Long id;
    private String testName;
    private String testCode;
    private String sampleType;
    private String normalRange;
    private BigDecimal price;
    private String testDescription;
}
