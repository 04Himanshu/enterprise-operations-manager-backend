package com.himanshu.EnterpriseOperationsManager;

import jakarta.annotation.PostConstruct;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class EnterpriseOperationsManagerApplicationTests {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    public void testEncoding() {
        String raw = "test";
        String encoded = "$2a$12$UuxrY4xIqy2Wx1WI1KFuQ.CyXSm/8KKBLmmguh.xKxTmzJecp3EKq";
        System.out.println("Password matches? " + passwordEncoder.matches(raw, encoded));
    }

}
