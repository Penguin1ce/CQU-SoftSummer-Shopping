package com.example.service.impl;

import com.example.entity.Account;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = userMapper.findByEmail(username);
        System.out.println("loadUserByUsername: " + username);
        if (account == null) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }
        System.out.println(account);
        return User.withUsername(account.getEmail())
                .password(account.getPassword())
                .authorities("ROLE_" + account.getRole().replace("ROLE_", "")) // 强制加上前缀
                .build();

    }

    @Override
    public Account findByEmail(String email) {
        return userMapper.findByEmail(email);
    }

    @Override
    public int getNumberOfUsers() {
        return userMapper.getNumberOfUsers();
    }
}
