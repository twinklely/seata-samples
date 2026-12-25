package com.example.seata.samples.xa.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.seata.samples.xa.order.model.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
