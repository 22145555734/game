package com.sipc115.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sipc115.mapper.UserMapper;
import com.sipc115.pojo.entity.User;
import com.sipc115.pojo.vo.Result;
import com.sipc115.pojo.vo.UserRank;
import com.sipc115.service.UserService;
import com.sipc115.util.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public List<UserRank> rank() {
        return userMapper.rank();

    }

    //注册
    @Override
    public Result register(User user) {
        user.setUpdateTime(LocalDateTime.now());
        User user1 = this.findByStudentId(user.getStudentId());
        System.out.println();
        if((user1!=null)){
            return Result.error("学号已存在");
        }
        if(user.getName()==""||user.getName()==null){
            return Result.error("名字不能为空");
        }
        log.info("注册用户:{}",user);
        user.setFrontend(0);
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

    @Override
    public Result check(User user) {

        log.info("员工{}登录", user);
        User e = this.userServiceLogIn(user);

        //如果登录成功需要生成令牌并下发令牌
        if (e != null) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("name", e.getName());
            claims.put("StudentId", e.getStudentId());
            String jwt = JwtUtils.generateJwt(claims);
            if (jwt != null) {
                return Result.success(jwt);
            } else {
                // JWT生成失败的情况
                log.error("JWT生成失败");
                return Result.error("JWT生成失败，请稍后重试");
            }
        }
        //如果登录失败需要返回错误信息
        return Result.error("账号或密码错误");
    }
}
