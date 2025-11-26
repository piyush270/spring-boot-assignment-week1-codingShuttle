package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "database.name", havingValue = "production")
public class ProdDB implements DB{

    public void getData(){
        System.out.println("Production DB");
    }
}
