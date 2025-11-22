package com.himanshu.EnterpriseOperationsManager.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDto {
    private Long id;
    private String customerName;
    private String customerUsername;
    private LocalDateTime orderDate;
    private boolean paymentStatus;
    private String status;
    private List<OrderItemDto> orderItems;
}
