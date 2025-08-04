package com.sipc115.service;

import com.sipc115.pojo.entity.User;
import com.sipc115.pojo.vo.Result;
import com.sipc115.pojo.vo.UserRank;

import java.util.List;


public interface UserService {
    List<User> list();

    List<UserRank> rank();

    Result register(User user);

    User findByStudentId(String studentId);

    User userServiceLogIn(User user);

    Result check(User user);
}
