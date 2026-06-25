package com.itheima.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.param.StudentParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentMapper studentMapper;

    @Override
    public PageResult<Student> pageQuery(StudentParam studentParam) {
        PageHelper.startPage(studentParam.getPage(),studentParam.getPageSize());
        List<Student> students = studentMapper.pageQuery(studentParam);
        Page<Student> p = (Page<Student>) students;
        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Override
    public void delStudentById(List<Integer> ids) {
        studentMapper.delStudentById(ids);
    }

    @Override
    public void addStudent(Student student) {
        LocalDateTime time = LocalDateTime.now();
        student.setCreatTime(time);
        student.setUpdateTime(time);
        studentMapper.addStudent(student);
    }

    @Override
    public Student queryStudentById(Integer id) {
        return studentMapper.queryStudentById(id);
    }

    @Override
    public void updateStudent(Student student) {
        LocalDateTime time = LocalDateTime.now();
        student.setUpdateTime(time);
        studentMapper.updateStudent(student);
    }

    @Override
    public void updateViolationById(Integer id, Integer score) {
        Student student = new Student();
        LocalDateTime time = LocalDateTime.now();
        student.setUpdateTime(time);
        studentMapper.updateViolationById(id,score);
    }

    @Override
    public List<Student> queryAll() {

        return studentMapper.queryAll();


    }
}
