package com.sipc115.service.Impl;

import com.sipc115.mapper.UserMapper;
import com.sipc115.pojo.Result;
import com.sipc115.pojo.User;
import com.sipc115.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public List<User> list() {
        return userMapper.list();
    }

    //排名
    @Override
    public List<User> rank() {
        List<User> testLei= userMapper.rank();
        log.info(testLei.toString());
        return userMapper.rank();
    }

    //注册
    @Override
    public Result register(User user) {
        log.info("注册用户:{}",user);
         userMapper.register(user);
         return Result.success("注册成功");
    }

    //根据学号查用户
    @Override
    public User findByStudentId(String studentId) {
        return userMapper.findByStudentId(studentId);
    }

    @Override
    public User userServiceLogIn(User user) {
        try {
            log.info("开始用户登录，传入参数: {}", user);
            User result = userMapper.userMapperLogIn(user);
            log.info("用户登录操作完成，返回结果: {}", result);
            return result;
        } catch (Exception e) {
            log.error("用户登录时发生异常，传入参数: {}", user, e);
            return null;
        }
    }
}
