package com.itheima.mapper;

import com.itheima.pojo.OperateLog;
import com.itheima.pojo.param.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OperateLogMapper {

    @Insert("insert into operate_log (operate_emp_id, operate_time, class_name, method_name, method_params, return_value, cost_time) " +
            "values ( #{operateEmpId}, #{operateTime}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime})")
    void Insert(OperateLog operateLog);

    List<OperateLog> list(EmpQueryParam empQueryParam);
}
