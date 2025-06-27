package com.example.service.impl;

import com.example.entity.Student;
import com.example.mapper.HelloMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloServiceImpl implements com.example.service.HelloService {

    @Autowired
    HelloMapper mapper;

    @Override
    public Student findStudentBySid(int sid) {
        return mapper.selectBySid(sid);
    }
}
