package com.itheima.controller;


import com.itheima.pojo.Emp;
import com.itheima.pojo.param.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;


    /*@GetMapping
    public Result page(Integer page, Integer pageSize, String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){

        log.info("分页查询：{}，{},{},{},{},{}",page,pageSize,name,gender,begin,end);
        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageResult);
    }*/

    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询：{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result add(@RequestBody Emp emp){
        log.info("添加员工：{}",emp);
        empService.addEmp(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result del(@RequestParam List<Integer> ids){

        log.info("删除员工：{}", ids);
        empService.delById(ids);
        return Result.success();

    }

    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id){
        log.info("根据ID查询员工：{}",id);
        Emp emp = empService.queryById(id);
        return Result.success(emp);
    }

    @PutMapping()
    public Result upd(@RequestBody Emp emp){
        log.info("修改员工数据：{}",emp);
        empService.updateEmp(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有员工");
        List<Emp> empList = empService.queryAll();
        return Result.success(empList);
    }

}
