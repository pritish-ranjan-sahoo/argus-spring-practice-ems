package com.employee.management.aspects;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("@annotation(logAspect)")
    public void logBefore(String msg, JoinPoint joinPoint) {
        log.info("Log before method - " + msg + " - " + joinPoint.getSignature().getName());
    }

    @After("@annotation(logAspect)")
    public void logAfter(String msg, JoinPoint joinPoint){
        log.info("Log after method - " + msg + " - " + joinPoint.getSignature().getName());
    }

    @Around("@annotation(logAspect)")
    public void logAround(String msg, ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("Log around method - before " + msg + " - " + joinPoint.getSignature().getName());
        joinPoint.proceed();
        log.info("Log around method - after " + msg + " - " + joinPoint.getSignature().getName());

    }


}
