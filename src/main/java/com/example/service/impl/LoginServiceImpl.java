package com.example.service.impl;

import com.example.entity.Account;
import com.example.mapper.LoginMapper;
import com.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    LoginMapper loginMapper;

    @Override
    public Account login(String email, String password) {
        return loginMapper.login(email, password);
    }

    @Override
    public Account findByEmail(String email) {
        return loginMapper.findByEmail(email);
    }


}
