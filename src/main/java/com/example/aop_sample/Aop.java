package com.example.aop_sample;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class Aop {

    @Pointcut("execution(* com.example.aop_sample..*(..))")
    public void loggingJoinPoint() {

    }
    @Before("loggingJoinPoint()")
    public void before(JoinPoint joinPoint) {
        log.info("Before method invoked.{}",joinPoint.getSignature().getName());
    }
    @After("loggingJoinPoint()")
    public void after(JoinPoint joinPoint) {
        log.info("After method invoked.{}",joinPoint.getSignature().getName());
    }
    @AfterReturning("loggingJoinPoint()")
    public void afterReturning(JoinPoint joinPoint) {
        log.info("After returning method invoked.{}",joinPoint.getSignature().getName());
    }
    @Around("loggingJoinPoint()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Around before:"+joinPoint.getSignature().getName());
        //main method
        Object result = joinPoint.proceed();
        System.out.println("Around after:"+joinPoint.getSignature().getName());
        return result;
    }
    /*
    @AfterThrowing(value = "loggingJoinPoint()",throwing = "e")
    public void throwExc(JoinPoint joinPoint,Exception e) {
        log.info("Throw exception invoked.{}",e.getMessage());
    }*/
    @AfterThrowing(value = "loggingJoinPoint()", throwing = "e")
    public void throwExc(JoinPoint joinPoint, Exception e) {
        System.out.println("======= THROW EXCEPTION =======");
        System.out.println("Error: " + e.getMessage());
        System.out.println("Method: " + joinPoint.getSignature().getName());
        log.info("Throw exception invoked. {}", e.getMessage());
    }
}
