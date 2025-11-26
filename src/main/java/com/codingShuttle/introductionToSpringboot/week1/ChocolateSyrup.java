package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "syrup.name", havingValue = "chocolate")
public class ChocolateSyrup implements Syrup{
    @Override
    public String getSyrup() {
        return "Chocolate Syrup";
    }
}
