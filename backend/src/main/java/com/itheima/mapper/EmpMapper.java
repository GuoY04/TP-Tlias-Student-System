package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.param.EmpQueryParam;
import com.itheima.pojo.param.ReportEmpGenderData;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;


@Mapper
public interface EmpMapper {

    // ----------------------------------------   原始分页方法   ---------------------------------------

//    @Select("select count(*) from emp")
//    public Long count();
//
//    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start,Integer pageSize);

    // ----------------------------------------   pageHelper实现   ---------------------------------------

//    public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true,keyProperty = "id")// MyBatis：主键返回---获取到生成的主键
    @Insert("insert into emp(username,password,name,gender,phone,job,salary," +
            "image,dept_id,entry_date,create_time,update_time) " +
            "values (#{username},#{password},#{name},#{gender},#{phone},#{job}," +
            "#{salary},#{image},#{deptId},#{entryDate},#{createTime},#{updateTime})")
    void addEmp(Emp emp);

    void delEmp(List<Integer> ids);

//    @Select("select id,username,name,gender,phone,image,dept_id,entry_date,job,salary from emp where id =#{id}")
//    Emp queryEmpById(Integer id);

    // 复杂SQL实现
    Emp queryEmpById(Integer id);

    @Select("select id, username, name, gender, phone, job, " +
            "salary, image, entry_date, dept_id, create_time, update_time from emp")
    List<Emp> queryAll();

    @Update("update emp set username=#{username},name=#{name},gender=#{gender},image=#{image}," +
            "dept_id=#{deptId},entry_date=#{entryDate},job=#{job},salary=#{salary} " +
            "where id=#{id}")
    void updateEmpById(Emp emp);

}
