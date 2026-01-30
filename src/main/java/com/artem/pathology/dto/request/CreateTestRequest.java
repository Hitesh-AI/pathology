package com.artem.pathology.dto.request;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateTestRequest {

    @NotBlank
    private String testName;

    @NotBlank
    private String testCode;

    private String sampleType;
    private String normalRange;

    @NotNull
    private BigDecimal price;
}
