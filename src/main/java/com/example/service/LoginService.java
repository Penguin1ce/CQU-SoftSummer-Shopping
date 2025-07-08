package com.example.service;

import com.example.entity.Account;

public interface LoginService {
    Account login(String email, String password);

    Account findByEmail(String email);
}
