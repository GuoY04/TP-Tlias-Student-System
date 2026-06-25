package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.param.StudentParam;

import java.util.List;

public interface StudentService {

    PageResult<Student> pageQuery(StudentParam studentParam);

    void delStudentById(List<Integer> ids);

    void addStudent(Student student);

    Student queryStudentById(Integer id);

    void updateStudent(Student student);

    void updateViolationById(Integer id, Integer score);

    List<Student> queryAll();
}
