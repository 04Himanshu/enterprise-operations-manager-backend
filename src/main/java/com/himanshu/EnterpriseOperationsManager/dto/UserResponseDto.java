package com.himanshu.EnterpriseOperationsManager.dto;

import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import lombok.Data;

import java.util.Set;

@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String username;
    private Set<RoleType> roles;
}
