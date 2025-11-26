package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "syrup.name", havingValue = "strawberry")
public class StrawberrySyrup implements Syrup{


    @Override
    public String getSyrup() {
        return "StrawBerry Syrup";
    }
}
