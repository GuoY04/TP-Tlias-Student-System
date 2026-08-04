package com.itheima.service;

import com.itheima.pojo.param.ReportEmpGenderData;
import com.itheima.pojo.param.ReportEmpJobData;
import com.itheima.pojo.param.ReportStudentClazzData;
import com.itheima.pojo.param.ReportStudentDegreeData;

import java.util.List;

/**
 * 报表服务接口
 * 该接口定义了一系列用于查询各类报表数据的方法
 */
public interface ReportService {
    /**
     * 查询员工性别分布数据
     * @return 包含员工性别分布数据的列表
     */
    List<ReportEmpGenderData> queryEmpGender();

    /**
     * 查询员工职位分布数据
     * @return 包含员工职位分布数据的信息
     */
    ReportEmpJobData queryEmpJob();

    /**
     * 查询学生学位分布数据
     * @return 包含学生学位分布数据的列表
     */
    List<ReportStudentDegreeData> queryStudentDegree();

    /**
     * 查询学生总数统计数据
     * @return 包含学生总数统计的数据信息
     */
    ReportStudentClazzData queryStudentClazz();
}
