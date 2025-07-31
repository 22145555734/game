package com.sipc115.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sipc115.mapper.UserMapper;
import com.sipc115.pojo.vo.Result;
import com.sipc115.pojo.entity.User;
import com.sipc115.pojo.vo.UserRank;
import com.sipc115.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public List<User> list() {
        return userMapper.selectList(null);
    }

    //排名
    @Override
    public List<User> rank() {

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        // 1. 指定查询字段，包含计算的 total_badges
        queryWrapper.select(
                "name",
                "student_id",
                "update_time",
                "(forntend + backend + product + security + algorithm + iot + game) AS total_badges"
        );
        // 2. 设置排序：先按 total_badges 降序，再按 update_time 降序
        queryWrapper.orderByDesc("total_badges")
                .orderByDesc("update_time");
        // 3. 执行查询
        return userMapper.selectList(queryWrapper);

    }

    //注册
    @Override
    public Result register(User user) {
        log.info("注册用户:{}",user);
        user.setForntend(0);
        user.setBackend(0);
        user.setProduct(0);
        user.setSecurity(0);
        user.setAlgorithm(0);
        user.setIot(0);
        user.setGame(0);
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    //根据学号查用户
    @Override
    public User findByStudentId(String studentId) {
        // 构建查询条件：student_id = #{studentId}
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);  // eq 表示 "等于"
        // 执行查询（返回一个符合条件的对象）
        return userMapper.selectOne(queryWrapper);
    }

    @Override
    public User userServiceLogIn(User user) {
        // 构建查询条件：student_id = ? AND name = ?
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", user.getStudentId())  // 第一个条件：student_id 等于传入值
                .eq("name", user.getName());            // 第二个条件：name 等于传入值（链式调用）

        // 执行查询（返回符合条件的唯一用户）
        return userMapper.selectOne(queryWrapper);
    }
}
