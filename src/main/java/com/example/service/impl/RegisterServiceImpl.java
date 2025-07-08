package com.example.service.impl;

import com.example.entity.Account;
import com.example.mapper.RegisterMapper;
import com.example.service.RegisterService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RegisterServiceImpl implements RegisterService {
    RegisterMapper registerMapper;

    @Autowired
    public void setRegisterMapper(RegisterMapper registerMapper) {
        this.registerMapper = registerMapper;
    }

    @Override
    public Boolean register(String name, String email, String password, String role) {
        try {
            Account account = registerMapper.getAccountByEmail(email);
            if (account == null) {
                log.info(email + "尝试注册");
                return registerMapper.insertIntoAccount(name, email, password, role);
            }
            log.info(email + "注册失败");
            return false;
        } catch (Exception e) {
            log.info(email + "注册失败");
            return false;
        }
    }
}
