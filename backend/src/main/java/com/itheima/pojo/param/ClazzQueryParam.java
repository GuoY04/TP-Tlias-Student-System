package com.itheima.pojo.param;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 班级查询参数类
 * 用于封装班级查询所需的参数信息
 */
@Data
public class ClazzQueryParam {

    // 班级名称
    private String name;
    // 查询开始日期
    private LocalDate beginDate;
    // 查询结束日期
    private LocalDate endDate;

    // 当前页码
    private Integer page = 1;
    // 每页大小
    private Integer pageSize = 10;

}
