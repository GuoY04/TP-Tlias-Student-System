package com.itheima.aop;

import com.itheima.Util.CurrentHolder;
import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Aspect
@Component
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("execution(* com.itheima.controller.*.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable{

        long startTime = System.currentTimeMillis();

        Object result = pjp.proceed();

        long endTime = System.currentTimeMillis();

        long costTime = endTime - startTime;

        Matcher matcher = Pattern.compile("code=\\d, msg=.*?,").matcher(result.toString());

        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(getCurrentUserId()); // 员工ID
        operateLog.setOperateTime(LocalDateTime.now()); // 时间记录
        operateLog.setClassName(pjp.getTarget().getClass().getName());
        operateLog.setMethodName(pjp.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(pjp.getArgs()));
        operateLog.setReturnValue(matcher.find()?matcher.group(0):"Null");
        operateLog.setCostTime(costTime);

        operateLogMapper.Insert(operateLog);
        return result;

    }

    private Integer getCurrentUserId() {
        Integer userId = CurrentHolder.getCurrentId();;
        return userId;
    }

}
