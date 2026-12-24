package com.twinklely.seata.samples.at.account.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.twinklely.seata.samples.at.account.model.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface AccountMapper extends BaseMapper<Account> {

    @Update("update account_tbl set money = money - #{money} where user_id = #{userId}")
    int updateMoneyAndId(@Param("money") int money, @Param("userId") String userId);
}
