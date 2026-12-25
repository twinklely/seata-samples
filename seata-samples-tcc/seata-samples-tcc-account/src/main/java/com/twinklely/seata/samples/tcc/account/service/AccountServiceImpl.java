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
        log.info("预检查 userId:{}, money:{}", userId, money);
        return "10001".equals(userId);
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
