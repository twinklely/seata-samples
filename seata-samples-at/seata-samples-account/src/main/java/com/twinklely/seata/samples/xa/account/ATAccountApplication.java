package com.twinklely.seata.samples.xa.account;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
public class ATAccountApplication {

    public static void main(String[] args) {
        SpringApplication.run(ATAccountApplication.class, args);
    }

}
