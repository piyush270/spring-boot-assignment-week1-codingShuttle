package com.codingShuttle.introductionToSpringboot.week1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Scope("prototype")
public class Apple {
    public void eatApple(){
        System.out.println(" I am eating apple");
    }

    @PostConstruct
    public void buildBeforeUse(){
        System.out.println(" Apple is creating before use");
    }

    @PreDestroy
    public void destroyApple(){
        System.out.println("Apple Object has been destroyed");
    }
}
