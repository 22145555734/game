package com.sipc115.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sipc115.pojo.entity.User;
import com.sipc115.pojo.vo.UserRank;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT" +
            "    name," +
            "    student_id,update_time," +
            "    (frontend + backend + product + security + algorithm + iot + game) AS total_badges\n" +
            "FROM users order by total_badges desc, update_time DESC;")

    List<UserRank> rank();
}
