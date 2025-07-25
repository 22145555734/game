package com.sipc115.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sipc115.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
