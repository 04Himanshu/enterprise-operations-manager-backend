package com.himanshu.EnterpriseOperationsManager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDto {
    private String name;
    private String username;
    private String password;
    private String phone;
    private String address;
}
