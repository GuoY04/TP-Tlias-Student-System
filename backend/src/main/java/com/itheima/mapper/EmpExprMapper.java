package com.itheima.mapper;


import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    void addEmpExpr(List<EmpExpr> exprList);

    void delEmpExpr(List<Integer> empIds);

//    @Select("select id,begin,end,company,job,emp_id from emp_expr where emp_id = #{empId}")
//    List<EmpExpr> queryEmpExprById(Integer empId);
}
