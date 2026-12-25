package com.twinklely.seata.samples.xa.order.service;

import com.twinklely.seata.samples.xa.order.mapper.OrderMapper;
import com.twinklely.seata.samples.xa.api.AccountService;
import com.twinklely.seata.samples.xa.api.Order;
import com.twinklely.seata.samples.xa.api.OrderService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@DubboService
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @DubboReference(check = false)
    private AccountService accountService;

    @Override
    public Order create(String userId, String commodityCode, int orderCount) {
        com.twinklely.seata.samples.xa.order.model.Order orderDb = new com.twinklely.seata.samples.xa.order.model.Order(userId, commodityCode, orderCount, 100*orderCount);
        int insert = orderMapper.insert(orderDb);
        Order order = new Order();
        order.setUserId(orderDb.getUserId());
        order.setCommodityCode(orderDb.getCommodityCode());
        order.setCount(orderDb.getCount());
        order.setMoney(orderDb.getMoney());
        order.setId(orderDb.getId());

        accountService.debit(userId, orderDb.getMoney());
        return order;
    }
}
