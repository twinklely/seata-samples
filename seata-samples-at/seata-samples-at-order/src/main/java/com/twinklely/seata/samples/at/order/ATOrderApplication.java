package com.twinklely.seata.samples.at.order;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@EnableDubbo
@SpringBootApplication
public class ATOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(ATOrderApplication.class, args);
    }

}
