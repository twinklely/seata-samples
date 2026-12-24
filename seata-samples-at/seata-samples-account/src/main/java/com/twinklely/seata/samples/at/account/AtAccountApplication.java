package com.twinklely.seata.samples.at.account;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
public class AtAccountApplication {

    public static void main(String[] args) {
        SpringApplication.run(AtAccountApplication.class, args);
    }

}
