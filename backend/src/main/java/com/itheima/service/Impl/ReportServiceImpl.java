package com.itheima.service.Impl;

import com.itheima.mapper.ReportMapper;
import com.itheima.pojo.param.ReportEmpGenderData;
import com.itheima.pojo.param.ReportEmpJobData;
import com.itheima.pojo.param.ReportStudentClazzData;
import com.itheima.pojo.param.ReportStudentDegreeData;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 报表服务实现类
 * 实现ReportService接口，提供各类报表数据的查询功能
 */
@Service
public class ReportServiceImpl implements ReportService {

    /**
     * 自动注入报表数据访问层
     * 用于执行数据库操作，获取各类报表数据
     */
    @Autowired
    ReportMapper reportMapper;

    /**
     * 查询员工性别分布数据
     * @return 返回员工性别分布数据的列表
     */
    @Override
    public List<ReportEmpGenderData> queryEmpGender() {
        return reportMapper.queryEmpGender();
    }

    /**
     * 查询员工职位分布数据
     * 将数据库查询结果转换为职位列表和对应数量列表
     * @return 返回包含职位列表和数量列表的ReportEmpJobData对象
     */
    @Override
    public ReportEmpJobData queryEmpJob() {
        // 从数据库查询原始数据
        List<Map<String,Object>> list = reportMapper.queryEmpJob();
        // 提取职位信息
        List<String> jobList = list.stream().map(dataMap -> dataMap.get("pos").toString()).toList();
        // 提取数量信息
        List<Long> dataList = list.stream().map(dataMap -> (Long) dataMap.get("total")).toList();
        // 构建并返回结果对象
        return new ReportEmpJobData(jobList,dataList);
    }

    /**
     * 查询学生学历分布数据
     * @return 返回学生学历分布数据的列表
     */
    @Override
    public List<ReportStudentDegreeData> queryStudentDegree() {
        return reportMapper.queryStudentDegree();
    }

    /**
     * 查询学生总数数据
     * @return 返回学生总数数据对象
     */
    @Override
    public ReportStudentClazzData queryStudentClazz() {

        // 1.调用mapper查询数据库返回数据
        List<Map<Object,Object>> list = reportMapper.queryStudentClazz();

        // 2.匹配班级列
        List<Object> cls = list.stream().map(dataMap -> dataMap.get("clz")).toList();

        // 3.匹配数据列
        List<Object> dats = list.stream().map(dataM -> dataM.get("dat")).toList();


        return new ReportStudentClazzData(cls,dats);
    }
}
