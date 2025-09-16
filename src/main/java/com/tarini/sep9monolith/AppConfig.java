package com.tarini.sep9monolith;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig
{
    @Bean("myNumber_1") // POJO TO BEAN CREATION HAS REAL VALUE FROM DATA SHARING PERSPECTIVE
    @Scope("singleton")
    MyNumber getMyNumber()
    {
        MyNumber num = new MyNumber();// POJO INVOCATION | CLASS -> OBJECT
        num.setI(100); // INITIALIZING THE OBJECT
        return num;
    }

    @Bean("myNumber_2") // POJO TO BEAN CREATION HAS REAL VALUE FROM DATA SHARING PERSPECTIVE
    @Scope("prototype") // default scope is called singleton
    MyNumber getMyNumber2()
    {
        MyNumber num = new MyNumber();// POJO INVOCATION | CLASS -> OBJECT
        num.setI(200); // INITIALIZING THE OBJECT
        return num;
    }
}
