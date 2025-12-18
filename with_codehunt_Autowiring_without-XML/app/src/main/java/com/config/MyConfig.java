package com.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
@ComponentScan(basePackages = {"employee","Controller","ser.service","repo.repositary"})
public class MyConfig {

    @Bean
    public List<String> list(){
        return Arrays.asList("java1","java2","java3");
    }

}
