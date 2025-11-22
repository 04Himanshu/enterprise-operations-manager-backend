package com.himanshu.EnterpriseOperationsManager.service;

import com.himanshu.EnterpriseOperationsManager.dto.UserRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.UserResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.User;
import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AdminService {

    UserResponseDto promoteUserToStaff(UserRequestDto username);

    List<User> getUsers();
}
