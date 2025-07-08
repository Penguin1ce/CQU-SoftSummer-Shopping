package com.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RoleMapper {
    @Select("""
                SELECT r.name
                FROM role r
                JOIN account_role ar ON r.id = ar.role_id
                WHERE ar.aid = #{aid}
            """)
    List<String> findRolesByAid(@Param("aid") int aid);
}