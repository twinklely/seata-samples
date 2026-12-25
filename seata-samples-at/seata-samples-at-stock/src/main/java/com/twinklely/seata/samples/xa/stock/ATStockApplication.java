package com.twinklely.seata.samples.xa.stock;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
public class ATStockApplication {

    public static void main(String[] args) {
        SpringApplication.run(ATStockApplication.class, args);
    }

}
