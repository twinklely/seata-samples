package com.twinklely.seata.samples.tcc.business;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
public class TccBusinessApplication {

    public static void main(String[] args) {
        SpringApplication.run(TccBusinessApplication.class, args);
    }

}
