package com.example.controller;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.service.LoginService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Slf4j
@Controller
public class LoginController {

    LoginService loginService;

    LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public ModelAndView login() {
        log.info("访问login");
        return new ModelAndView("login");
    }

    @PostMapping(value = "/login", produces = "application/json")
    @ResponseBody
    public String check(@RequestBody Map<String, String> json, HttpSession session) {
        String email = json.get("email");
        String password = json.get("password");

        Account tem = loginService.login(email, password);
        if (tem != null) {
            System.out.println("查到账户: " + tem);
            session.setAttribute("Account", tem);
            session.setMaxInactiveInterval(1800);
            log.info("查到账户: {}", tem);
        } else {
            System.out.println("登录失败，账号或密码错误");
            log.info("登录失败，账号或密码错误");
        }
        JSONObject object = new JSONObject();
        object.put("success", tem != null);
        return object.toString();
    }

}
