package com.himanshu.EnterpriseOperationsManager.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {
    private String productName;
    private int quantity;
    private double price;
    private double totalPrice;
}
