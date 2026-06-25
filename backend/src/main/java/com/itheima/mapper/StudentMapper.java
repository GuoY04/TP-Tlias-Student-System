package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.param.StudentParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface StudentMapper {


    List<Student> pageQuery(StudentParam studentParam);

    void delStudentById(List<Integer> ids);

    @Insert("INSERT INTO student(name, no, gender, phone, id_card, " +
            "is_college, address, degree, graduation_date, clazz_id, " +
            "create_time, update_time) " +
            "VALUES (#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege}," +
            "#{address},#{degree},#{graduationDate},#{clazzId},#{creatTime}," +
            "#{updateTime})")
    void addStudent(Student student);

    @Select("select id, name, no, gender, phone, id_card, is_college, address, " +
            "degree, graduation_date, clazz_id, violation_count, violation_score, " +
            "create_time, update_time from student where id=#{id}")
    Student queryStudentById(Integer id);

    @Update("update student set name=#{name},no=#{no},gender=#{gender},phone=#{phone}," +
            "id_card=#{idCard},is_college=#{isCollege},address=#{address},degree=#{degree}," +
            "graduation_date=#{graduationDate},clazz_id=#{clazzId}," +
            "violation_count=#{violationCount},violation_score=#{violationScore}," +
            "update_time=#{updateTime} where id=#{id}")
    void updateStudent(Student student);

    @Update("update student set violation_count=violation_count+1, " +
            "violation_score=violation_score+#{score} where id=#{id}")
    void updateViolationById(Integer id, Integer score);

    @Select("select id, name, no, gender, phone, id_card, is_college, address, " +
            "degree, graduation_date, clazz_id, violation_count, violation_score, " +
            "create_time, update_time from student")
    List<Student> queryAll();
}
