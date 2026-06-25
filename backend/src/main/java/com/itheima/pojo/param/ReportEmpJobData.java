package com.itheima.pojo.param;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * ReportEmpJobData类
 * 用于存储员工工作报告相关数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportEmpJobData {

    // 岗位列表，存储岗位名称的字符串集合
    List<String> jobList;
    // 数据列表，存储与岗位对应的数据值的Long类型集合
    List<Long> dataList;

}
