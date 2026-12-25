package com.twinklely.seata.samples.xa.account;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.apache.seata.spring.annotation.datasource.EnableAutoDataSourceProxy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
@EnableAutoDataSourceProxy(dataSourceProxyMode = "XA")
public class XAAccountApplication {

    public static void main(String[] args) {
        SpringApplication.run(XAAccountApplication.class, args);
    }

}
