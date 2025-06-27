package com.example.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@Accessors(chain = true)
public class User {
    String uid;
    String name;
    String email;
}
