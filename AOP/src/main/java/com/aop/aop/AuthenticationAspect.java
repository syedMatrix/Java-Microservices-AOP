package com.aop.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuthenticationAspect {
    @Pointcut("within(com.aop.aop..*)")
    public void authentication(){
    }
    @Pointcut("execution(* com.aop.aop.ShoppingCart.*(..))")
    public void authorization(){

    }
    @Before("authentication() && authorization()")
    public void authenticate(){
        System.out.println("Authenticating the request");
    }
}
