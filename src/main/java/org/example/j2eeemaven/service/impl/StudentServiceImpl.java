package org.example.j2eeemaven.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.j2eeemaven.mapper.StudentMapper;
import org.example.j2eeemaven.pojo.Student;
import org.example.j2eeemaven.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public boolean addStudent(Student student) {
        return studentMapper.insert(student) > 0;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentMapper.selectList(null);
    }

    @Override
    public Student getById(Long id) {
        return studentMapper.selectById(id);
    }
}