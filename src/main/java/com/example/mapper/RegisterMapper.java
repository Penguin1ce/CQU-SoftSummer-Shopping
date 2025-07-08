package com.example.mapper;

import com.example.entity.Account;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RegisterMapper {
    @Insert("INSERT INTO Account(name, email, password,role) VALUES (#{name}, #{email}, #{password}, #{role})")
    Boolean insertIntoAccount(@Param("name") String name,
                              @Param("email") String email,
                              @Param("password") String password,
                              @Param("role") String role);

    @Select("select * from Account where email = #{email}")
    Account getAccountByEmail(@Param("email") String email);
}
