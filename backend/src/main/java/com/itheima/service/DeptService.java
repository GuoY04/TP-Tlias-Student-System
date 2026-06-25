package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

/**
 * 部门服务接口
 * 该接口定义了部门相关的业务操作方法
 */
public interface DeptService {

    /**
     * 查询所有部门信息
     * @return 返回部门列表
     */
    List<Dept> findAll();

    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    void delDept(Integer id);

    /**
     * 添加新部门
     * @param dept 部门对象
     */
    void addDept(Dept dept);

    /**
     * 更新部门信息
     * @param dept 部门对象
     */
    void updateDept(Dept dept);

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 返回部门对象
     */
    Dept queryById(Integer id);
}
