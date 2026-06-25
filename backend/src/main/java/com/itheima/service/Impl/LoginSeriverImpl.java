package com.itheima.service.Impl;

import com.itheima.Util.JwtUtil;
import com.itheima.mapper.LoginMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.LoginInfo;
import com.itheima.service.LoginSeriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class LoginSeriverImpl implements LoginSeriver {

    @Autowired
    LoginMapper loginMapper;

    @Override
    public LoginInfo userLogin(Emp emp) {

        Emp empUser = loginMapper.selEmp(emp);

        if(empUser != null){
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("id", empUser.getId());
            dataMap.put("username", empUser.getUsername());

            String jwt = JwtUtil.generateJwt(dataMap);

            return  new LoginInfo(empUser.getId(), empUser.getUsername(), empUser.getName(),jwt);
        }
        return null;

    }
}
