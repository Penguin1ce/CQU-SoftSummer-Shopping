package com.example.controller;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.service.RegisterService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Controller
public class RegisterController {

    RegisterService registerService;

    @Autowired
    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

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
        boolean success = registerService.register(account.getName(), account.getEmail(), account.getPassword());

        if (success) {
            response.put("success", true);
        } else {
            response.put("success", false);
            response.put("message", "邮箱已存在或数据库异常");
        }

        return response;
    }
}
