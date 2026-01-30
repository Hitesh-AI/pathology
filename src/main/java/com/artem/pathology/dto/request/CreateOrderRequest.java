package com.artem.pathology.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotBlank
    private String patientName;

    @NotBlank
    private String phone;

    @NotNull
    private Long testId;
}
