package com.itheima.aTest;


import com.itheima.pojo.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class SessionController {

    @GetMapping("s1")
    public Result setSession(HttpSession session){
        log.info("setHttpSession：{}",session.hashCode());
        session.setAttribute("loginUser","tom");
        return Result.success();
    }

    @GetMapping("/s2")
    public Result getSession(HttpServletRequest request){
        HttpSession session = request.getSession();
        log.info("getHttpSession：{}",session.hashCode());
        Object loginUser = session.getAttribute("loginUser");
        return  Result.success(loginUser);
    }

}
