package com.example.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest req,
                             HttpServletResponse resp,
                             Object handler) throws IOException {

        String uri = req.getRequestURI();
        if (uri.startsWith("/static") ||
                uri.equals("/login") ||
                uri.equals("/register") ||
                uri.equals("/order/pay/return") ||
                uri.equals("/order/pay/notify")) {
            return true;
        }

        if (req.getSession().getAttribute("Account") != null) {
            return true;
        }

        // 按上下文动态拼接，避免硬编码
        resp.sendRedirect(req.getContextPath() + "/login");
        return false;
    }
}
