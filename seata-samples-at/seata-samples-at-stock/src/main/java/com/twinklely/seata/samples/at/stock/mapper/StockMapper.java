package com.twinklely.seata.samples.at.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.twinklely.seata.samples.at.stock.model.Stock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface StockMapper extends BaseMapper<Stock> {

    @Update("update stock_tbl set `count` = `count` - #{count} where commodity_code = #{commodityCode}")
    int updateCount(@Param("commodityCode") String commodityCode, @Param("count") Integer count);
}
