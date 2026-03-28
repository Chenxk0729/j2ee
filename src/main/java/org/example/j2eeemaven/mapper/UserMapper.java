package org.example.j2eeemaven.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.j2eeemaven.pojo.User;
import java.util.List;

// @Mapper 告诉 SpringBoot：这是 MyBatis 的接口
@Mapper
public interface UserMapper {
    // 方法1：查询所有用户
    List<User> selectAllUser();

    // 方法2：根据 id 查询一个用户
    User selectUserById(Long id);
}