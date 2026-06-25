package com.itheima.mapper;

import com.itheima.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginMapper {


    @Select("select id, username, password, name, gender, phone, job, salary, image, entry_date, dept_id, " +
            "create_time, update_time from emp where username=#{username} and password=#{password}")
    Emp selEmp(Emp emp);
}
