package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public Apple getApple(){
        return new Apple();
    }
}
