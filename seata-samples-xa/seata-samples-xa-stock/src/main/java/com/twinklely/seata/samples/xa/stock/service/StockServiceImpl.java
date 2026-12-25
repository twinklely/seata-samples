package com.twinklely.seata.samples.xa.stock.service;

import com.twinklely.seata.samples.xa.api.StockService;
import com.twinklely.seata.samples.xa.stock.mapper.StockMapper;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@DubboService
public class StockServiceImpl implements StockService {

    @Autowired
    private StockMapper stockMapper;

    @Override
    public void deduct(String commodityCode, int count) {
        stockMapper.updateCount(commodityCode, count);
    }

}
