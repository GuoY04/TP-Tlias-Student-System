package com.itheima.pojo.param;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * ReportStudentCountData类用于存储学生统计报告的数据
 * 包含班级列表和数据列表两个主要属性
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportStudentCountData {

    // 班级列表，存储班级相关的对象信息
    List<Object> clazzList;
    // 数据列表，存储统计数据相关的对象信息
    List<Object> dataList;

}
