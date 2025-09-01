package com.firstproject.introduction.Introductiontospringboot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class Apple {
    void eatApple(){
        System.out.println("i like eatting apple");
    }
    @PostConstruct
    void callthisBeforeAppleIsUserd(){
        System.out.println("creating the apple beforw apple");
    }
   @PreDestroy
    void callThisBeforeDestory(){
        System.out.println("Destroying the Apple Bean");
   }
}
