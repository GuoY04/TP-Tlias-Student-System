package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.param.ClazzQueryParam;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> pageQuery(ClazzQueryParam clazzQueryParam);

    void delClazzById(Integer id);

    void addClazz(Clazz clazz);

    Clazz queryClazzById(Integer id);

    void updateClazz(Clazz clazz);

    List<Clazz> queryList();
}
