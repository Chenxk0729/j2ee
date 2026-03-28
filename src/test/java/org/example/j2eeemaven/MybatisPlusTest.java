package org.example.j2eeemaven;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Select;
import org.example.j2eeemaven.mapper.StudentMapper;
import org.example.j2eeemaven.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MybatisPlusTest {

    @Autowired
    private StudentMapper studentMapper;

    @Test
    public void testSelectAll() {
        // 正确写法：selectList(null) 表示无条件查询
        List<Student> students = studentMapper.selectList(null);
        students.forEach(System.out::println);
    }

    @Test
    public void testInsert() {
        Student student = new Student();
        student.setStuName("陈锡垲");
        student.setStuAge(21);
        student.setStuEmail("1234567890@qq.com");
        student.setCreateTime(new java.util.Date());

        int rows = studentMapper.insert(student);
        System.out.println("插入影响行数：" + rows);
    }

    @Test
    public void testNormalPage() {
        int pageNo = 1;
        int pageSize = 2;
        int offset = (pageNo - 1) * pageSize;

        List<Student> students = studentMapper.selectByPage(offset, pageSize);
        long total = studentMapper.countTotal();

        System.out.println("========== 普通分页查询结果 ==========");
        System.out.println("总记录数：" + total);
        System.out.println("当前页码：" + pageNo);
        System.out.println("每页条数：" + pageSize);
        students.forEach(System.out::println);
    }

    @Test
    public void testMybatisPlusPage() {
        int pageNo = 1;
        int pageSize = 2;
        Page<Student> page = new Page<>(pageNo, pageSize);
        IPage<Student> studentPage = studentMapper.selectPage(page, null);

        System.out.println("========== MyBatis-Plus 分页查询结果 ==========");
        System.out.println("总记录数：" + studentPage.getTotal());
        System.out.println("当前页码：" + studentPage.getCurrent());
        System.out.println("每页条数：" + studentPage.getSize());
        System.out.println("总页数：" + studentPage.getPages());
        studentPage.getRecords().forEach(System.out::println);
    }
}