package com.example.service;

import com.example.entity.CategoryV0;

import java.util.List;

public interface CategoryService {
    List<CategoryV0> list();

    List<CategoryV0> listWithCount();
}
