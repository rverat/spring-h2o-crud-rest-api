package com.example.demo.crud.config;

import com.example.demo.crud.person.mapper.PersonMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersonConfig {

    @Bean
    public PersonMapper personMapper() {
        return new PersonMapper();
    }
}
