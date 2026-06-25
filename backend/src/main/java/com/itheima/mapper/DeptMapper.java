package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 部门数据访问接口
 * 使用MyBatis提供的注解方式实现数据库操作
 */
@Mapper
public interface DeptMapper {

    /*
    * 查询所有部门数据
    * @return 返回包含所有部门信息的List集合
    * */
    @Select("select id,name,create_time,update_time from dept")
    List<Dept> findAll();


    /**
     * 根据ID删除部门数据
     * @param id 部门ID
     */
    @Delete("delete from dept where id=#{id}")
    void delDept(Integer id);

    /**
     * 添加新部门
     * @param dept 包含部门信息的Dept对象
     */
    @Insert("insert into dept(name,create_time,update_time) " +
            "values(#{name},#{createTime},#{updateTime})")
    void addDept(Dept dept);

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 返回对应的Dept对象
     */
    @Select("select id, name, create_time, update_time from dept where id=#{id}")
    Dept queryById(Integer id);

    /**
     * 更新部门信息
     * @param dept 包含更新后部门信息的Dept对象
     */
    @Update("update dept set name=#{name}, update_time=#{updateTime} where id = #{id}")
    void updateDept(Dept dept);

}
