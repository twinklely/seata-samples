package com.twinklely.seata.samples.xa.business.service;

import com.alibaba.fastjson.JSON;
import com.twinklely.seata.samples.xa.api.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@DubboService
public class BusinessServiceImpl implements BusinessService {

    @DubboReference(check = false)
    private StockService stockService;

    @DubboReference(check = false)
    private OrderService orderService;


    @Override
    @GlobalTransactional(timeoutMills = 300000, name = "dubbo-samples-seata-xa-commit")
    public void purchaseCommit(String userId, String commodityCode, int orderCount) {
        stockService.deduct(commodityCode,orderCount);
        Order order = orderService.create(userId, commodityCode, orderCount);
        log.info(JSON.toJSONString(order));
        //throw new RuntimeException("出现错误");
    }

    @Override
    @GlobalTransactional(timeoutMills = 300000, name = "dubbo-samples-seata-xa-rollback")
    public void purchaseRollback(String userId, String commodityCode, int orderCount) {
        stockService.deduct(commodityCode,orderCount);
        Order order = orderService.create(userId, commodityCode, orderCount);
        log.info(JSON.toJSONString(order));
        throw new RuntimeException("purchaseRollback.....");
    }
}
