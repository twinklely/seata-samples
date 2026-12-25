package com.twinklely.seata.samples.tcc.business.service;

import com.twinklely.seata.samples.tcc.api.AccountService;
import com.twinklely.seata.samples.tcc.api.OrderService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

@Service
public class BusinessService {

    @DubboReference
    private AccountService accountService;

    @DubboReference
    private OrderService orderService;

    @GlobalTransactional
    public void commit(String userId) {
        boolean prepare = accountService.prepare(null, userId, 100);
        if ("10001".equals(userId)) {
            throw new RuntimeException("需要回滚");
        }
        orderService.prepare(null, userId, "STOCK_001", 1, 100);
    }


}
