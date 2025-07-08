package com.example.controller;

import com.example.entity.Account;
import com.example.service.RegisterService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Controller
public class RegisterController {

    @Autowired
    private RegisterService registerService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public ModelAndView register() {
        log.info("访问register");
        return new ModelAndView("register");
    }

    @PostMapping("/register")
    @ResponseBody
    public Map<String, Object> register(@RequestBody Account account) {

        log.info("收到注册请求: {}", account);
        Map<String, Object> response = new HashMap<>();
        String encodedPassword = passwordEncoder.encode(account.getPassword());
        String role = "ROLE_USER"; // 默认角色为用户
        boolean success = registerService.register(account.getName(), account.getEmail(), encodedPassword, role);

        if (success) {
            response.put("success", true);
        } else {
            response.put("success", false);
            response.put("message", "邮箱已存在或数据库异常");
        }

        return response;
    }
}
