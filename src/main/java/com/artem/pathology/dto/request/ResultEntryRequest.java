package com.artem.pathology.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResultEntryRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String resultValue;

    private String technicianNotes;
}
