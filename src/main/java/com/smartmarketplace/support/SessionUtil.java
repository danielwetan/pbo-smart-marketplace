package com.smartmarketplace.support;

import jakarta.servlet.http.HttpSession;

public final class SessionUtil {

    private SessionUtil() {
    }

    public static Long userId(HttpSession session) {
        return (Long) session.getAttribute("userId");
    }

    public static String role(HttpSession session) {
        return (String) session.getAttribute("role");
    }

    public static boolean isBuyer(HttpSession session) {
        return "BUYER".equals(role(session));
    }

    public static boolean isSeller(HttpSession session) {
        return "SELLER".equals(role(session));
    }
}
