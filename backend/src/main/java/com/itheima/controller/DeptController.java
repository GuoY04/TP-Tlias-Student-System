package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 部门控制器类，处理部门相关的HTTP请求
 * 使用@RestController注解标记该类为RESTful控制器
 */
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    //有lombok可以直接以注解的形式在类上添加@Slf4j
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    DeptService deptService;

    /**
     * 查询所有部门数据的接口方法
     * @return 返回包含所有部门数据的Result对象
     */
    @GetMapping
    public Result query(){
        log.info("查询全部部门");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);

    }

    /**
    * 删除部门接口
    * @param id 部门ID(如果服务端和客户端参数名一致可以省略@RequestParam注解)
    * @return 返回操作结果
    */
    @DeleteMapping
    public Result del(Integer id){
        log.info("根据id删除部门：{}",id);
        deptService.delDept(id);
        return Result.success();
    }

    /**
     * 添加部门的请求处理方法
     * @param dept 包含部门信息的请求体，以JSON格式传递
     * @return 返回一个操作结果对象，表示操作是否成功
     */
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门：{}",dept);
        deptService.addDept(dept);
        return Result.success();
    }

    /**
     * 根据ID查询部门信息
     * @param id 部门ID，通过路径变量传递
     * @return 返回包含部门信息的Result对象
     */
    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id){
        log.info("根据ID查询部门：{}",id);
        Dept dept = deptService.queryById(id);
        return Result.success(dept);
    }

    /**
     * 更新部门信息的请求处理方法
     * @param dept 包含更新后部门信息的请求体，以JSON格式传递
     * @return 返回操作结果对象，表示操作是否成功
     */
    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("更新部门：{}",dept);
        deptService.updateDept(dept);
        return Result.success();
    }

}
