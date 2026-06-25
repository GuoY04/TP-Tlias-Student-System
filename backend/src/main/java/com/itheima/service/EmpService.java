package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.param.EmpQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface EmpService {
//    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void addEmp(Emp emp);

    void delById(List<Integer> ids);

    Emp queryById(Integer id);

    List<Emp> queryAll();

    void updateEmp(Emp emp);
}
