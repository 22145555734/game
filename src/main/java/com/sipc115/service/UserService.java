package com.sipc115.service;

import com.sipc115.vo.Result;
import com.sipc115.entity.User;

import java.util.List;


public interface UserService {
    List<User> list();

    List<User> rank();

    Result register(User user);

    User findByStudentId(String studentId);

    User userServiceLogIn(User user);
}
