package com.example.seata.samples.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.seata.samples.order.model.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
