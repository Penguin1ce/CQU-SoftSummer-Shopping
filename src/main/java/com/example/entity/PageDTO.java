package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageDTO<T> {
    private List<T> records;
    private int pageNum;
    private int pageSize;
    private long total;

    public int getPages() {          // ★ 前端要用
        return (int) Math.ceil((double) total / pageSize);
    }
}