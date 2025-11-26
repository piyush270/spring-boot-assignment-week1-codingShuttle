package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(Frosting frosting,
                     Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }
    public void bakeCake(){
        String frostingType = frosting.getFrostingType();
        String syrupType = syrup.getSyrup();

        System.out.println("We are Baking cake using " + frostingType + " and " + syrupType);
    }
}
