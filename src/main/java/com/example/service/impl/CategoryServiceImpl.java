package com.example.service.impl;


import com.example.mapper.CategoryMapper;
import com.example.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.entity.CategoryV0;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryMapper mapper;

    @Override
    public List<CategoryV0> list() {
        return mapper.list();
    }

    @Override
    public List<CategoryV0> listWithCount() {
        return mapper.listWithCount();
    }
}
