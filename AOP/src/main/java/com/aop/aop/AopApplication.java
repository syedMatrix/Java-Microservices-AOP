package com.aop.aop;

import com.aop.aop.Config.BeanConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class AopApplication {

    public static void main(String[] args) {
        ApplicationContext  context = new AnnotationConfigApplicationContext(BeanConfig.class);
        ShoppingCart cart = context.getBean(ShoppingCart.class);
        cart.addToShoppingCart("items");
    }

}
