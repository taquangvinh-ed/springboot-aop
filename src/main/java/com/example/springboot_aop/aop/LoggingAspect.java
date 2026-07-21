package com.example.springboot_aop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.text.DateFormat;
import java.time.LocalDateTime;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(* com.example.springboot_aop.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Before method: " + joinPoint.getSignature().getName() + " at " + now);
    }

    @After("execution(* com.example.springboot_aop.service.*.*(..))")
    public void logAfter(JoinPoint joinPoint){
        LocalDateTime now = LocalDateTime.now();
        DateFormat dateFormat = DateFormat.getDateInstance();
        System.out.println("After method: " + joinPoint.getSignature().getName() + " at " + dateFormat);
    }
    @AfterThrowing(pointcut = "execution(* com.example.springboot_aop.service.*.*(..))", throwing = "error")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Exception in method: " + joinPoint.getSignature().getName() + " at " + now + ". Exception: " + error.getMessage());
    }
}
