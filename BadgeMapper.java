package com.sipc115.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Map;

@Mapper
public interface BadgeMapper {
    @Update("UPDATE users SET ${field} = 1 WHERE student_id=#{studentId}")
    Integer updateBadgeState(String studentId, String field);

    //键是字段名，值是字段值
    @Select("SELECT frontend, backend, product, security, algorithm, iot, game " +
            "FROM users WHERE student_id = #{studentId}")
    Map<String, Integer> getAllBadgeState(String studentId);
}