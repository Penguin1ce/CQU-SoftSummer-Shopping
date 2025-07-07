package com.example.mapper;

import com.example.entity.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginMapper {
    @Select("select * from Account where email = #{email} and password = #{password}")
    Account login(@Param("email") String email, @Param("password") String password);

    @Select("select * from Account where email = #{email}")
    Account findByEmail(@Param("email") String email);
}
