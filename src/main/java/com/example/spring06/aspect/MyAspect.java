package com.example.spring06.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import com.example.spring06.dto.Register;

// @Aspect
@Component
public class MyAspect {

    @Pointcut("execution(* com.example.spring06.controller..*(..))")
    public void doAllController() {
    }

    @Pointcut("execution(* com.example.spring06.controller.TestController.*(..))")
    public void doTestController() {
    }

    @Pointcut("execution(* com.example.spring06.controller.BradController.*(..))")
    public void doBradController() {
    }

    // -------------------------------
    @Before("doTestController()")
    public void doBefore() {
        System.out.println("doBefore");
    }

    @After("doTestController()")
    public void doAfter() {
        System.out.println("doAfter");
    }

    @Around("doAllController()")
    public Object doAllAround(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("------aroundAll1------");
        Object obj = joinPoint.proceed();
        System.out.println("------aroundAll2------");
        return obj;
    }

    @Around("doTestController()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("aroundTest1");
        Object obj = joinPoint.proceed();
        System.out.println("aroundTest2");
        return obj;
    }

    @Before("doBradController()")
    public void doBradBefore(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        String type = joinPoint.getSignature().getDeclaringTypeName();

        Object[] args = joinPoint.getArgs();

        if (args != null) {
            if (args[0] instanceof Register) {
                Register reg = (Register) args[0];
                System.out.println(reg.getAccount());
                System.out.println(reg.getPasswd());
                System.out.println(reg.getName());
                String account = reg.getAccount().toUpperCase();
                reg.setAccount(account);
            }
        }

        // System.out.printf("%s:%s\n", name, type);
        // if (args != null) {
        // for (int i = 0; i < args.length; i++) {
        // System.out.println(args[i]);
        // if (args[i] instanceof String) {
        // args[i] = ((String) args[i]).toUpperCase();
        // }
        // }
        // }

    }

    @Around("doBradController()")
    public Object doBradAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if (args != null && args.length > 0 && args[0] instanceof String) {
            args[0] = ((String) args[0]).toUpperCase();
        }
        return joinPoint.proceed(args);
    }

}
