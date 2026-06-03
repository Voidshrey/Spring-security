//package com.springRest.demo.logger;
//
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.After;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Component;
//
//import java.util.Objects;
//
//@Aspect
//@Component
//public class EmployeeLogger {
//    private final Logger LOGGER = LoggerFactory.getLogger(EmployeeLogger.class);
//
//    @Before("execution(* com.springRest.demo..*(..))")
//    public void logBefore(JoinPoint jp){
//        LOGGER.info("Method {} is called in {}", jp.getSignature().getName() , jp.getSignature().getDeclaringTypeName());
//    }
//
//    @After("execution(* com.springRest.demo..*(..))")
//    public void logAfter(JoinPoint jp){
//        LOGGER.info("Method {} is executed in {}", jp.getSignature().getName() , jp.getSignature().getDeclaringTypeName());
//    }
//
//    @Around("execution(* com.springRest.demo.controller..*(..))")
//    public Object logAround(ProceedingJoinPoint jp) throws Throwable {
//
//        long start = System.currentTimeMillis();
//        Object obj = jp.proceed();
//        long stop = System.currentTimeMillis();
//
//        LOGGER.info("Method {} is executed in {} ms ", jp.getSignature().getName() , (stop - start));
//
//        return  obj;
//    }
//
//     // if we want to send args or validate the args before sending to actual method
//
//    @Around("execution(* com.springRest.demo.controller..*(..)) && args(id)")
//    public Object logAroundValidate(ProceedingJoinPoint jp, Long id) throws Throwable {
//
//        if(id < 0){
//            LOGGER.info("the input {} has -ve values in it ", id);
//            id = -id;
//        }
//        Object obj = jp.proceed(new Object[]{id});
//        return  obj;
//    }
//
//}
