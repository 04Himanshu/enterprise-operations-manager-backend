package com.himanshu.EnterpriseOperationsManager.dto;

import lombok.Data;

@Data
public class CustomerResponseDto {
    private Long id;
    private String name;
    private String username;
    private String phone;
    private String address;
}
