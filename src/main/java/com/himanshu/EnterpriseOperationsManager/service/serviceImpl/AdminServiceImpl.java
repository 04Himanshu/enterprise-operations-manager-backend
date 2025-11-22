package com.himanshu.EnterpriseOperationsManager.service.serviceImpl;

import com.himanshu.EnterpriseOperationsManager.dto.UserRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.UserResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.User;
import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import com.himanshu.EnterpriseOperationsManager.error.customException.DuplicateEntryException;
import com.himanshu.EnterpriseOperationsManager.error.customException.ResourceNotFoundException;
import com.himanshu.EnterpriseOperationsManager.repository.UserRepository;
import com.himanshu.EnterpriseOperationsManager.service.AdminService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    @Transactional
    @Override
    public UserResponseDto promoteUserToStaff(UserRequestDto username) {
        User existingUser = userRepository.findByUsername(username.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (existingUser.getRoles().contains(RoleType.STAFF)) {
            throw new DuplicateEntryException("User Already a Staff Member");
        }

        existingUser.getRoles().add(RoleType.STAFF);

        userRepository.save(existingUser);

        return modelMapper.map(existingUser, UserResponseDto.class);
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }


}
