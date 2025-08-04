package com.sipc115.controller;

import com.sipc115.pojo.entity.User;
import com.sipc115.pojo.vo.Result;
import com.sipc115.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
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
        return Result.success(userService.rank());
    }


    @PostMapping("/user/register")
    public Result register(@RequestBody User user) {
        return userService.register(user);
    }


    @PostMapping("/user/login")
    public Result login(@RequestBody User user) {
        return userService.check(user);
    }
}
