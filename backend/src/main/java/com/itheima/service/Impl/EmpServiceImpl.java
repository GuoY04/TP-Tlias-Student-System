package com.itheima.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpExpr;
import com.itheima.pojo.param.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    public static final String DEFAULT_PASSWORD = "123456";

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // ----------------------------------------   原始分页方法   ---------------------------------------
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //1.调用Mapper，查询总记录数
//        Long total = empMapper.count();
//
//        //2.调用Mapper，查询结果列表
//        Integer start = (page-1)*pageSize;
//        List<Emp> rows = empMapper.list();
//
//        //3.封装结果
//        return new PageResult<Emp>(total,rows);
//
//    }

    // ----------------------------------------   pagehelper实现   ---------------------------------------
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
//        PageHelper.startPage(page,pageSize);
//
//        List<Emp> empList = empMapper.list(name,gender,begin,end);
//
//        Page<Emp> p = (Page<Emp>)empList;
//        return new PageResult<>(p.getTotal(), p.getResult());
//    }
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());

        List<Emp> empList = empMapper.list(empQueryParam);

        Page<Emp> p = (Page<Emp>)empList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Transactional // 实务注解
    @Override
    public void addEmp(Emp emp) {
        // 1.保存员工信息
        emp.setPassword(passwordEncoder.encode(DEFAULT_PASSWORD));
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.addEmp(emp);

        // 2.保存员工经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.addEmpExpr(exprList);
        }

    }

    @Transactional
    @Override
    public void delById(List<Integer> ids) {

        // 1.根据id批量删除员工信息
        empMapper.delEmp(ids);

        // 2.根据id批量删除员工经历
        empExprMapper.delEmpExpr(ids);

    }

//    @Transactional
//    @Override
//    public Emp queryById(Integer id) {
//
//        // 1.根据id查询员工
//        Emp emp = empMapper.queryEmpById(id);
//
//        // 2.根据id查询员工工作经历
//        emp.setExprList(empExprMapper.queryEmpExprById(id));
//
//        // 3.返回
//        return emp;
//
//    }

    // 复杂sql实现
    @Override
    public Emp queryById(Integer id) {
        return empMapper.queryEmpById(id);
    }

    @Override
    public List<Emp> queryAll() {
        return empMapper.queryAll();
    }

    @Override
    @Transactional
    public void updateEmp(Emp emp) {
        LocalDateTime time = LocalDateTime.now();
        emp.setUpdateTime(time);
        // 1.修改员工信息
        empMapper.updateEmpById(emp);

        if(emp.getExprList()!=null){

            // 删除
            empExprMapper.delEmpExpr(Arrays.asList(emp.getId()));

            // 插入新数据
            Integer empId = emp.getId();
            List<EmpExpr> exprList = emp.getExprList();
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.addEmpExpr(exprList);

        }



    }

}
