package com.example.entity;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Account {
    int aid;
    String name;
    String email;
    String password;
    String role;
}
