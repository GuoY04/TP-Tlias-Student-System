package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.param.StudentParam;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping
    public Result page(StudentParam studentParam){
        log.info("分页查询：{}",studentParam);
        PageResult<Student> studentList = studentService.pageQuery(studentParam);
        return Result.success(studentList);
    }

    @DeleteMapping("/{ids}")
    public Result del(@PathVariable List<Integer> ids){
        log.info("根据ID批量删除学员：{}",ids);
        studentService.delStudentById(ids);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("新增学员：{}",student);
        studentService.addStudent(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selId(@PathVariable Integer id){
        log.info("根据ID查询学员：{}",id);
        Student student = studentService.queryStudentById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result upd(@RequestBody Student student){
        log.info("修改学员信息：{}",student);
        studentService.updateStudent(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updVio(@PathVariable Integer id,@PathVariable Integer score){
        log.info("违纪处分：{},{}",id,score);
        studentService.updateViolationById(id,score);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有学员");
        List<Student> students = studentService.queryAll();
        return Result.success(students);
    }


}
