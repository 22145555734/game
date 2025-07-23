package com.sipc115.controller;

import com.sipc115.pojo.Result;
import com.sipc115.service.UserService;
import com.sipc115.util.RankUtil;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.sipc115.pojo.User;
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

    @GetMapping("/rank")
    public Result rank() {
        User userRank = new User();
        List<User> userRankList = userService.rank();


        List list =RankUtil.setRankList(userRankList);
        System.out.println(list.toString());
        return Result.success(list);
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
}
