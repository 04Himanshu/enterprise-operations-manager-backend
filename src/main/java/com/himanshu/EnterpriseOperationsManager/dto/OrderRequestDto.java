package com.himanshu.EnterpriseOperationsManager.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderRequestDto {
    private LocalDateTime orderDate;
    private String status;
    private Boolean paymentStatus;
}
