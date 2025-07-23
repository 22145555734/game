package com.sipc115.mapper;

import com.sipc115.pojo.Result;
import com.sipc115.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface UserMapper {


    @Select("select * from users")
    List<User> list();

    @Select("SELECT" +
            "    name," +
            "    student_id,update_time," +
            "    (forntend + backend + product + security + algorithm + iot + game) AS total_badges\n" +
            "FROM users order by total_badges desc, update_time DESC;")

    List<User> rank();

    @Insert("INSERT INTO users (name, student_id, update_time, forntend, backend, product, security, algorithm, iot, game)\n" +
            "VALUES (#{name}, #{studentId},#{updateTime}, 0, 0, 0, 0, 0, 0, 0);")
    void register(User user);

    @Select("SELECT * FROM users WHERE student_id = #{studentId};")
    User findByStudentId(String studentId);

    @Select("select * from users where student_id = #{studentId} and name = #{name}")
    User userMapperLogIn(User user);
}
