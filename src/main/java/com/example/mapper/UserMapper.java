package com.example.mapper;

import com.example.entity.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface UserMapper {
    @Select("select * from Account where email = #{email}")
    Account findByEmail(String email);


    @Select("select count(*) from Account")
    int getNumberOfUsers();
}
