package com.itheima.interceptor;

import com.itheima.Util.CurrentHolder;
import com.itheima.Util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
//@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 1.获取请求url
        String url = request.getRequestURI();
        String method = request.getMethod();

        // 2.判断该请求url中是否包含login
        if(url.contains("login")){
            log.info("拦截器：登录请求，放行");
            return true;
        }

        // 3.获取请求头中的令牌
        String jwt = request.getHeader("token");

        // 4.判断令牌是否存在
        if(!StringUtils.hasLength(jwt)){
            log.info("拦截器：获取到jwt令牌为空，错误！");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 5.解析token
        try{
            Claims claims = JwtUtil.parseJwt(jwt);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
        }catch (Exception e){
            log.warn("拦截器：解析令牌失败，错误！: {}", e.getMessage());
//            e.printStackTrace();
//            log.info("拦截器：解析令牌失败，错误！");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        log.info("拦截器：令牌合法，放行 -> {}-{}",method,url);

        return true;

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentHolder.remove();
    }

}
