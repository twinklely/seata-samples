package com.twinklely.seata.samples.xa.business.web;

import com.twinklely.seata.samples.xa.api.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusinessController {
    @Autowired
    private BusinessService businessService;

    @GetMapping("commit")
    public ResponseEntity<String> commit(@RequestParam(required = false, defaultValue = "ACC_001") String userId,
                         @RequestParam(required = false, defaultValue = "STOCK_001") String commodityCode,
                         @RequestParam(required = false, defaultValue = "1") int orderCount) {
        businessService.purchaseCommit(userId, commodityCode, orderCount);
        return ResponseEntity.ok("success");
    }

    @GetMapping("rollback")
    public ResponseEntity<String> rollback(@RequestParam(required = false, defaultValue = "ACC_001") String userId,
                                         @RequestParam(required = false, defaultValue = "STOCK_001") String commodityCode,
                                         @RequestParam(required = false, defaultValue = "1") int orderCount) {
        businessService.purchaseRollback(userId, commodityCode, orderCount);
        return ResponseEntity.ok("success");
    }
}
