package com.himanshu.EnterpriseOperationsManager.dto;

import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class LoginResponseDto {
    private Long id;
    private String username;
    private String jwtToken;
    private List<String> roles;

    public LoginResponseDto(Long id, String username, String jwtToken, List<String> roles) {
        this.id = id;
        this.username = username;
        this.jwtToken = jwtToken;
        this.roles = roles;
    }
}
