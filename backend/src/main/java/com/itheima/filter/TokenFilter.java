package com.itheima.filter;

import com.itheima.Util.CurrentHolder;
import com.itheima.Util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import java.io.IOException;

@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 1.获取请求
        String url = request.getRequestURI();

        // 2.判断请求url在是否包含login，如果包含，说明是登录操作，放行。
        if(url.contains("login")){

            log.info("登录请求，放行");
            chain.doFilter(request, response);
            return;

        }

        // 3.获取请求中的令牌
        String jwt = request.getHeader("token");

        // 4.判断令牌是否存在，如果不存在，返回错误结果（未登录）。
        if(!StringUtils.hasLength(jwt)){
            log.info("获取到的jws令牌为空，错误！");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // 5.解析token，如果解析失败，返回错误的结果（未登录）。
        try{
            Claims claims = JwtUtil.parseJwt(jwt);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("令牌合法，放行！");
        } catch (Exception e){
            e.printStackTrace();
            log.info("解析令牌失败，错误！");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        chain.doFilter(request,response);

        CurrentHolder.remove();

    }
}
