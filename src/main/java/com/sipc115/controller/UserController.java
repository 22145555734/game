package com.sipc115.controller;

import com.sipc115.util.JwtUtils;
import com.sipc115.pojo.vo.Result;
import com.sipc115.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.sipc115.pojo.entity.User;
@Slf4j
@CrossOrigin(origins = "*")
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public Result insert() {
        userService.list();
        return Result.success(userService.list());
    }


    @GetMapping("/user/rank")
    public Result rank() {
        User userRank = new User();
        return Result.success(userService.rank());
    }


    @PostMapping("/user/register")
    public Result register(@RequestBody User user) {

        user.setUpdateTime(LocalDateTime.now());
        User user1 = userService.findByStudentId(user.getStudentId());
        System.out.println();
        if((user1!=null)){
            return Result.error("学号已存在");
        }
        if(user.getName()==""||user.getName()==null){
            return Result.error("名字不能为空");
        }
        return userService.register(user);
    }

    @PostMapping("/user/login")
    public Result login(@RequestBody User user) {
        try {
            log.info("员工{}登录", user);
            User e = userService.userServiceLogIn(user);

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
        } catch (Exception ex) {
            // 捕获登录过程中可能出现的异常
            log.error("登录过程中出现异常：", ex);
            return Result.error("登录过程中出现异常，请稍后重试");
        }
    }
}
