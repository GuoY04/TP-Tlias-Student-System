package com.itheima.controller;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.param.ClazzQueryParam;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    ClazzService clazzService;

    @GetMapping
    public Result QueryAll(ClazzQueryParam clazzQueryParam){
        log.info("分页查询：{}",clazzQueryParam);
        PageResult<Clazz> clazzList = clazzService.pageQuery(clazzQueryParam);;
        return Result.success(clazzList);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Integer id){
        log.info("根据ID删除班级：{}",id);
        clazzService.delClazzById(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz){
        log.info("添加新班级：{}",clazz);
        clazzService.addClazz(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id){
        log.info("根据ID查询班级：{}",id);
        Clazz aclazz = clazzService.queryClazzById(id);
        return Result.success(aclazz);
    }

    @PutMapping
    public Result upd(@RequestBody Clazz clazz){
        log.info("修改班级数据：{}",clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        List<Clazz> clazzList= clazzService.queryList();
        return Result.success(clazzList);
    }


}
