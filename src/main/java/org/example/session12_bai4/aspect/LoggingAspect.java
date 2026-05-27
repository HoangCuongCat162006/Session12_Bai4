package org.example.session12_bai4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Log trước khi vào controller
    @Before("execution(* com.example.studentmanagement.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {

        log.info("Đang gọi method: {}",
                joinPoint.getSignature().getName());

        log.info("Arguments: {}",
                Arrays.toString(joinPoint.getArgs()));
    }

    // Log khi service ném exception
    @AfterThrowing(
            pointcut = "execution(* com.example.studentmanagement.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowing(Exception ex) {

        log.warn("Exception xảy ra: {}", ex.getMessage());
    }

    // Đo thời gian thực thi controller
    @Around("execution(* com.example.studentmanagement.controller.*.*(..))")
    public Object measureTime(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info(
                "Method {} chạy trong {} ms",
                joinPoint.getSignature().getName(),
                (end - start)
        );

        return result;
    }
}
