package com.itheima.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.param.ClazzQueryParam;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> pageQuery(ClazzQueryParam clazzQueryParam) {

        // 1. 分页
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());

        // 2.根据名字查询班级信息
        List<Clazz> clazzList = clazzMapper.pageQuery(clazzQueryParam);

        // 3.判断班级状态
        for (Clazz row:clazzList){
            LocalDate time = LocalDate.now();
            if ((row.getBeginDate() != null)
                    && (row.getEndDate() != null)){

                if(time.isBefore(row.getBeginDate())){
                    row.setStatus("未开班");
                }
                else if(time.isAfter(row.getEndDate())){
                    row.setStatus("已结课");
                }
                else {
                    row.setStatus("在读中");

                }
            }
        }

        Page<Clazz> p = (Page<Clazz>)clazzList;

        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Override
    public void delClazzById(Integer id) {

        clazzMapper.delClazzById(id);

    }

    @Override
    public void addClazz(Clazz clazz) {
        LocalDateTime time = LocalDateTime.now();
        clazz.setCreateTime(time);
        clazz.setUpdateTime(time);

        clazzMapper.addClazz(clazz);
    }

    @Override
    public Clazz queryClazzById(Integer id) {
        return clazzMapper.queryClazzById(id);
    }

    @Override
    public void updateClazz(Clazz clazz) {
        LocalDateTime time = LocalDateTime.now();
        clazz.setUpdateTime(time);
        clazzMapper.updateClazz(clazz);
    }

    @Override
    public List<Clazz> queryList() {
        return clazzMapper.queryList();
    }
}
