package com.itheima.service.Impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 部门服务实现类
 * 实现了DeptService接口中定义的所有方法
 * 提供部门相关的业务逻辑处理
 */
@Service
public class DeptServiceImpl implements DeptService {

    /**
     * 自动注入部门数据访问层接口
     * 用于与数据库进行交互
     */
    @Autowired
    private DeptMapper deptMapper;

    /**
     * 查询所有部门信息
     * @return 返回部门列表
     */
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    @Override
    public void delDept(Integer id) {
        deptMapper.delDept(id);
    }

    /**
     * 添加新部门
     * @param dept 部门对象
     */
    @Override
    public void addDept(Dept dept) {
        // 设置创建时间和更新时间为当前时间
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.addDept(dept);
    }

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 返回部门对象
     */
    @Override
    public Dept queryById(Integer id) {
        return deptMapper.queryById(id);
    }

    /**
     * 更新部门信息
     * @param dept 部门对象
     */
    @Override
    public void updateDept(Dept dept) {
        // 更新时间为当前时间
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateDept(dept);
    }

}
