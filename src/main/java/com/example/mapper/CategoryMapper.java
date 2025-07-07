package com.example.mapper;


import com.example.entity.CategoryV0;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper {
    @Select("SELECT * FROM category ORDER BY sort ASC, id ASC")
    List<CategoryV0> list();

    @Select("""
                SELECT c.id, c.name, c.sort,          -- ★ 把 sort 也查出来
                       COUNT(p.id) AS prodCount
                  FROM category c
             LEFT JOIN product p ON p.category_id = c.id
              GROUP BY c.id, c.name, c.sort          -- ★ 加入 GROUP BY
              ORDER BY c.sort, c.id
            """)
    List<CategoryV0> listWithCount();
}