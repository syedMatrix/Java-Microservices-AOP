package com.aop.aop;

import org.springframework.stereotype.Component;

@Component
public class ShoppingCart {
    public void addToShoppingCart(String item){
        //logging
        //Authentication and Authorization
        //Sanitize
        //All these above are cross cutting concerns
        System.out.println("Added to shopping cart");
    }
}
