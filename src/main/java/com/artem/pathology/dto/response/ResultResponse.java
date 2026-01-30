package com.artem.pathology.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResultResponse {

    private Long resultId;
    private String orderNumber;
    private String patientName;
    private String testName;
    private String resultValue;
    private String technicianNotes;
    private LocalDateTime completedAt;
}
