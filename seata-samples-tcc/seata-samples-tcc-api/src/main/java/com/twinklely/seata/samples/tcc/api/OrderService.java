package com.twinklely.seata.samples.tcc.api;

import org.apache.seata.rm.tcc.api.BusinessActionContext;

public interface OrderService {

    boolean prepare(BusinessActionContext actionContext, String userId, String commodity, Integer count, Integer money);

    boolean commit(BusinessActionContext actionContext);

    boolean rollback(BusinessActionContext actionContext);
}
