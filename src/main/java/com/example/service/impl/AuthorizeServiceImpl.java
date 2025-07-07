package com.example.service.impl;

import com.example.entity.Account;
import com.example.mapper.LoginMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AuthorizeServiceImpl implements UserDetailsManager {
    @Autowired
    private LoginMapper accountMapper;

    @Override
    public void createUser(UserDetails user) {

    }

    @Override
    public void updateUser(UserDetails user) {

    }

    @Override
    public void deleteUser(String username) {

    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {

    }

    @Override
    public boolean userExists(String username) {
        return false;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Account account = accountMapper.findByEmail(email);
        if (account == null) {
            throw new UsernameNotFoundException("用户不存在：" + email);
        }

        // 将 Account 转换为 Spring Security 的 UserDetails 对象
        return User.builder()
                .username(account.getEmail())
                .password(account.getPassword())
                .authorities(Collections.emptyList()) // 或根据角色设定权限
                .build();
    }
}
