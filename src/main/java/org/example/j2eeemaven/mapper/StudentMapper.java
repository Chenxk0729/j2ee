package org.example.j2eeemaven.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.j2eeemaven.pojo.Student;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    @Select("SELECT stu_id, stu_name, stu_age, stu_email, create_time " +
            "FROM student " +
            "LIMIT #{offset}, #{limit}")
    List<Student> selectByPage(@Param("offset") int offset, @Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM student")
    long countTotal();
}