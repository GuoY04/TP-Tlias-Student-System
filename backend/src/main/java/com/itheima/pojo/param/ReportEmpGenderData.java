package com.itheima.pojo.param;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 员工性别数据报告类
 * 用于封装员工性别统计数据的实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportEmpGenderData {

    String name;
    Integer value;

}
