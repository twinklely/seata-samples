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
        log.info("预检查 userId:{}, money:{}", userId, money);
        return "10002".equals(userId);
    }

    @Override
    public boolean commit(BusinessActionContext actionContext) {
        Integer money = (Integer) actionContext.getActionContext("money");
        String userId = (String) actionContext.getActionContext("userId");
        log.info("提交 userId:{} money:{}", userId, money);
        assert money != null;
        return money.equals(100);
    }

    @Override
    public boolean rollback(BusinessActionContext actionContext) {
        Integer money = (Integer) actionContext.getActionContext("money");
        String userId = (String) actionContext.getActionContext("userId");
        log.info("回滚 userId:{} money:{}", userId, money);
        return true;
    }


}
