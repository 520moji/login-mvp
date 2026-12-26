package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {
    private final LoginService service = new LoginService();

    @Test
    void testValidLogin() { // AC-1
        String token = service.login("admin", "password123");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    void testWrongPassword() { // AC-2
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    void testEmptyInputs() { // AC-3
        assertNull(service.login("", "password123"));
        assertNull(service.login(null, null));
    }

    @Test
    void testUserNotFound() { // AC-4
        assertNull(service.login("unknown_user", "password123"));
    }

    @Test
    void testBruteForceLockout() { // V1.1 变更：防爆破断言
        for (int i = 0; i < 5; i++) {
            assertNull(service.login("v11user", "wrong" + i));
        }
        assertNull(service.login("v11user", "v11pass"),
                "连续 5 次失败后账号应被锁定，即使正确密码也不返回 Token");
    }
}
