package com.twinklely.seata.samples.tcc.account.service;

import com.twinklely.seata.samples.tcc.api.AccountService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextParameter;
import org.apache.seata.rm.tcc.api.TwoPhaseBusinessAction;

@Slf4j
@DubboService
public class AccountServiceImpl implements AccountService {

    @Override
    @TwoPhaseBusinessAction(name = "AccountService")
    public boolean prepare(BusinessActionContext actionContext,
                           @BusinessActionContextParameter("userId") String userId,
                           @BusinessActionContextParameter("money") Integer money) {
        log.info("prepare userId={}, money={}", userId, money);
        return "10001".equals(userId);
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
