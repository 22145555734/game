package com.sipc115.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sipc115.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
