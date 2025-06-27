package com.example.mapper;


import com.example.entity.Student;
import org.apache.ibatis.annotations.Select;

public interface HelloMapper {
    @Select("select * from where sid = #{sid}")
    Student selectBySid(int sid);
}
