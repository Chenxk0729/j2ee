package org.example.j2eeemaven.service;

import org.example.j2eeemaven.pojo.Student;
import java.util.List;

public interface StudentService {
    boolean addStudent(Student student);
    List<Student> getAllStudents();
    Student getById(Long id);
}