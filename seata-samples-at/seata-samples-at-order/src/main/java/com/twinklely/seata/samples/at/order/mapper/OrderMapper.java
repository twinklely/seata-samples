package com.twinklely.seata.samples.at.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.twinklely.seata.samples.at.order.model.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
