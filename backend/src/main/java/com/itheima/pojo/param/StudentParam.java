package com.itheima.pojo.param;

import lombok.Data;

@Data
public class StudentParam {

    String name;
    Integer degree;
    Integer clazzId;


    Integer page = 1;
    Integer pageSize = 10;

}
