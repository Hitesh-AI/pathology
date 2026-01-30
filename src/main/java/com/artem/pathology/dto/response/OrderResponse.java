package com.artem.pathology.dto.response;

import java.time.LocalDate;

import lombok.Data;

@Data
public class OrderResponse {

    private Long id;
    private String orderNumber;
    private String patientName;
    private String phone;
    private LocalDate orderDate;
    private String testName;
    private String status;
}
