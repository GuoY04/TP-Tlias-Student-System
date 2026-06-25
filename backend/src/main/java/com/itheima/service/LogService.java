package com.itheima.service;

import com.itheima.pojo.OperateLog;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.param.EmpQueryParam;

public interface LogService {

    PageResult<OperateLog> page(EmpQueryParam empQueryParam);

}
