package com.himanshu.EnterpriseOperationsManager.controller;


import com.himanshu.EnterpriseOperationsManager.dto.LoginRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.LoginResponseDto;
import com.himanshu.EnterpriseOperationsManager.dto.SignUpRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.SignupResponseDto;
import com.himanshu.EnterpriseOperationsManager.repository.UserRepository;
import com.himanshu.EnterpriseOperationsManager.security.AuthService;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.CustomerServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final CustomerServiceImpl customerService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequest) {
        SignupResponseDto signup = authService.signup(signupRequest);
        return ResponseEntity.ok(signup);
    }

    //    Testing
//    @GetMapping("/users")
//    public ResponseEntity<List<User>> getUsers() {
//        return ResponseEntity.ok(userRepository.findAll());
//    }
//
//    @GetMapping("/customers")
//    public ResponseEntity<List<Customer>> allCustomers() {
//        List<Customer> customers = customerService.allCustomers();
//        return ResponseEntity.ok(customers);
//    }
}
