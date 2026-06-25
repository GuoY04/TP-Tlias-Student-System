package com.itheima.pojo.param;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 员工查询参数类
 * 用于封装员工查询条件的数据
 */
@Data
public class EmpQueryParam {

    // 当前页码，默认值为1
    private Integer page = 1;
    // 每页显示条数，默认值为10
    private Integer pageSize = 10;
    // 员工姓名
    private String name;
    // 员工性别
    private Integer gender;
    // 查询开始日期，使用yyyy-MM-dd格式
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    // 查询结束日期，使用yyyy-MM-dd格式
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;

}
