package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    Integer id;
    String name;
    Integer no;
    Integer gender;
    String phone;
    String idCard;
    Integer isCollege;
    String address;
    Integer degree;
    LocalDate graduationDate;
    Integer clazzId;
    Integer violationCount;
    Integer violationScore;
    String clazzName;
    LocalDateTime creatTime;
    LocalDateTime updateTime;

}
