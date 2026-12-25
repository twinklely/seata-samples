package com.twinklely.seata.samples.xa.account.dubbo;

import com.twinklely.seata.samples.xa.account.mapper.AccountMapper;
import com.twinklely.seata.samples.at.api.AccountService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@DubboService
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountMapper accountMapper;


    @Override
    public void debit(String userId, int money) {
        accountMapper.updateMoneyAndId(money, userId);
    }
}
