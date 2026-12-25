package com.twinklely.seata.samples.tcc.order.service;

import com.twinklely.seata.samples.tcc.api.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextParameter;
import org.apache.seata.rm.tcc.api.TwoPhaseBusinessAction;

@Slf4j
@DubboService
public class OrderServiceImpl implements OrderService {

    @Override
    @TwoPhaseBusinessAction(name = "OrderService")
    public boolean prepare(BusinessActionContext actionContext, @BusinessActionContextParameter("userId") String userId,
                           @BusinessActionContextParameter("commodity") String commodity,
                           @BusinessActionContextParameter("count") Integer count,
                           @BusinessActionContextParameter("money") Integer money) {
        log.info("prepare userId={}, money={}", userId, money);
        return "10002".equals(userId);
    }

    @Override
    public boolean commit(BusinessActionContext actionContext) {
        Integer money = (Integer) actionContext.getActionContext("money");
        log.info("commit money={}", money);
        assert money != null;
        return money.equals(100);
    }

    @Override
    public boolean rollback(BusinessActionContext actionContext) {
        log.info("rollback money={}", actionContext.getActionContext("money"));
        return true;
    }


}
