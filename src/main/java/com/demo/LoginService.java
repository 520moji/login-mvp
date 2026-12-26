package com.demo;

import java.util.HashMap;
import java.util.Map;

public class LoginService {
    // V1.1 变更：用户凭证改用 static Map 存储
    private static final Map<String, String> USERS = new HashMap<>();
    // V1.1 变更：连续失败次数（防爆破）
    private static final Map<String, Integer> FAIL_COUNT = new HashMap<>();
    private static final int MAX_FAIL = 5;

    static {
        USERS.put("admin", "password123");
        USERS.put("v11user", "v11pass");
    }

    public String login(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return null; // 对应 AC-3
        }
        if (FAIL_COUNT.getOrDefault(username, 0) >= MAX_FAIL) {
            return null; // V1.1 变更：连续失败达阈值后锁定账号
        }
        String expected = USERS.get(username);
        if (expected != null && expected.equals(password)) {
            FAIL_COUNT.remove(username); // 登录成功清空失败计数
            return "TOKEN-" + System.currentTimeMillis(); // 对应 AC-1
        }
        FAIL_COUNT.merge(username, 1, Integer::sum);
        return null; // 对应 AC-2 / AC-4
    }
}
