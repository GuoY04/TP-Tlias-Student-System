package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.param.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClazzMapper {

    List<Clazz> pageQuery(ClazzQueryParam clazzQueryParam);

    @Delete("delete from clazz where id=#{id}")
    void delClazzById(Integer id);

    @Insert("insert into clazz(name,room,begin_date,end_date,master_id," +
            "subject,create_time,update_time)" +
            "values (#{name},#{room},#{beginDate},#{endDate},#{masterId}," +
            "#{subject},#{createTime},#{updateTime})")
    void addClazz(Clazz clazz);

    @Select("select id,name,room,begin_date,end_date,master_id," +
            "subject,create_time,update_time from clazz where id=#{id}")
    Clazz queryClazzById(Integer id);

    @Update("update clazz set name=#{name},room=#{room},begin_date=#{beginDate},end_date=#{endDate}," +
            "master_id=#{masterId},subject=#{subject},update_time=#{updateTime} where id=#{id}")
    void updateClazz(Clazz clazz);

    @Select("select id, name, room, begin_date, end_date, " +
            "master_id, subject, create_time, update_time from clazz")
    List<Clazz> queryList();
}
