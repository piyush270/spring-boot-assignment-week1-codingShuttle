package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "database.name", havingValue = "development")
public class DevDB implements DB {

    public void getData(){
        System.out.println("Development DB");
    }
}
