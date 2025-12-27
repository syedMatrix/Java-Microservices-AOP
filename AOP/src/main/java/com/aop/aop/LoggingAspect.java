package com.aop.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.aop.aop.ShoppingCart.addToShoppingCart(..))")
    public void beforeLogger(){
        System.out.println("Before Loggers");
    }
    @After("execution(* com..*.addToShoppingCart(..))")
    public void afterLogger(){
        System.out.println("After Loggers");
    }

}
