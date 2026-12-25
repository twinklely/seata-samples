package com.twinklely.seata.samples.tcc.api;

import org.apache.seata.rm.tcc.api.BusinessActionContext;

public interface AccountService {


    boolean prepare(BusinessActionContext actionContext, String userId, Integer money);


    boolean commit(BusinessActionContext actionContext);


    boolean rollback(BusinessActionContext actionContext);

}
