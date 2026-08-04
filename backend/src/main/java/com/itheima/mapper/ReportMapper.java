package com.itheima.mapper;

import com.itheima.pojo.param.ReportEmpGenderData;
import com.itheima.pojo.param.ReportStudentDegreeData;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * ReportMapper接口
 * 用于报表数据查询的映射接口，使用@Mapper注解标记为MyBatis的Mapper接口
 */
@Mapper
public interface ReportMapper {

    /**
     * 查询员工性别分布数据
     * @return 返回员工性别分布数据的列表
     */
    List<ReportEmpGenderData> queryEmpGender();

    /**
     * 查询员工职位分布数据

     * @return 返回以职位为key的员工职位分布数据的Map列表
     */
    @MapKey("") // 删了
    List<Map<String, Object>> queryEmpJob();

    /**
     * 查询学生学历分布数据
     * @return 返回学生学历分布数据的列表
     */
    List<ReportStudentDegreeData> queryStudentDegree();

    /**
     * 查询学生总数数据
     * @return 返回学生总数数据的对象
     */
    @MapKey("")
    List<Map<Object,Object>> queryStudentClazz();
}
