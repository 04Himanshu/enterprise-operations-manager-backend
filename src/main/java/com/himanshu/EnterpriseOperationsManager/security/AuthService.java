package com.himanshu.EnterpriseOperationsManager.security;

import com.himanshu.EnterpriseOperationsManager.configuration.AuthUtil;
import com.himanshu.EnterpriseOperationsManager.dto.LoginRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.LoginResponseDto;
import com.himanshu.EnterpriseOperationsManager.dto.SignUpRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.SignupResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.User;
import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import com.himanshu.EnterpriseOperationsManager.error.customException.DuplicateEntryException;
import com.himanshu.EnterpriseOperationsManager.repository.UserRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public LoginResponseDto login(@NotNull LoginRequestDto loginRequestDto) {

        Authentication authentication =
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        List<String> roles = user.getRoles()
                .stream()
                .map(RoleType::name)
                .toList();

        return new LoginResponseDto(
                user.getId(),
                user.getUsername(),
                token,
                roles
        );
    }

    public SignupResponseDto signUpInternal(@NotNull SignUpRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if (user != null) throw new DuplicateEntryException("User Already Exists");

        User buildUser = User.builder()
                .name(signupRequestDto.getName())
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .address(signupRequestDto.getAddress())
                .phone(signupRequestDto.getPhone())
                .roles(Set.of(RoleType.USER))
                .build();

        User user1 = userRepository.save(buildUser);
        return modelMapper.map(user1, SignupResponseDto.class);
    }

    public SignupResponseDto signup(SignUpRequestDto signupRequest) {
        return signUpInternal(signupRequest);
    }
}
