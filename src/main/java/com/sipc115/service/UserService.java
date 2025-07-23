package com.sipc115.service;

import com.sipc115.pojo.Result;
import com.sipc115.pojo.User;

import java.time.LocalDateTime;
import java.util.List;


public interface UserService {
    List<User> list();

    List<User> rank();

    Result register(User user);

    User findByStudentId(String studentId);

    User userServiceLogIn(User user);
}
