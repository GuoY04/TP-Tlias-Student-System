package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
//@Component
public class RecordTimeAspect {

//    切入点表达式的语法规则：
//        1. 方法的访问修饰符可以省略
//        2. 返回值可以使用*号代替（任意返回值类型）
//        3. 包名可以使用*号代替，代表任意包（一层包使用一个*）
//        4. 使用..配置包名，标识此包以及此包下的所有子包
//        5. 类名可以使用*号代替，标识任意类
//        6. 方法名可以使用*号代替，表示任意方法
//        7. 可以使用 *  配置参数，一个任意类型的参数
//        8. 可以使用.. 配置参数，任意个任意类型的参数
    @Around("execution(* com.itheima.controller.*.*(..))")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {

        long begin = System.currentTimeMillis();

        Object result = pjp.proceed();

        long end = System.currentTimeMillis();

        log.info("方法执行耗时：{}ms", end - begin);
        return result;

    }

}
