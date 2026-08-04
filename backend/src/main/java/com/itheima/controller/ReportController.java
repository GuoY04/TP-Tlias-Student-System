package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.pojo.param.ReportEmpGenderData;
import com.itheima.pojo.param.ReportEmpJobData;
import com.itheima.pojo.param.ReportStudentClazzData;
import com.itheima.pojo.param.ReportStudentDegreeData;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 报表控制器
 * 处理与报表相关的HTTP请求
 */
@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired // 自动注入ReportService实例
    ReportService reportService;

    /**
     * 获取员工性别统计数据
     * @return 返回包含员工性别统计数据的Result对象
     */
    @GetMapping("/empGenderData") // 定义GET请求的URL路径
    public Result empGender(){
        log.info("员工性别统计");
        List<ReportEmpGenderData> reportEmpGenderData = reportService.queryEmpGender();
        return Result.success(reportEmpGenderData);
    }

    /**
     * 获取员工工作统计数据
     * @return 返回包含员工工作统计数据的Result对象
     */
    @GetMapping("/empJobData")
    public Result empJob(){
        log.info("员工工作统计");
        ReportEmpJobData empJobData = reportService.queryEmpJob();
        return Result.success(empJobData);
    }

    /**
     * 获取学员学历统计数据
     * @return 返回包含学员学历统计数据的Result对象
     */
    @GetMapping("/studentDegreeData")
    public Result studentDegree(){
        log.info("学员学历统计");
        List<ReportStudentDegreeData> studentDegreeData = reportService.queryStudentDegree();
        return Result.success(studentDegreeData);
    }

    /**
     * 获取学员班级统计数据
     * @return 返回包含学员班级统计数据的Result对象
     */
    @GetMapping("/studentClazzData")
    public Result studentClazz(){
        log.info("学员班级统计");
        ReportStudentClazzData studentClazzData = reportService.queryStudentClazz();
        return Result.success(studentClazzData);
    }

}
