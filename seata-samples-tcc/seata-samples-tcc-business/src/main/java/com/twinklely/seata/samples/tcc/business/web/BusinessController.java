package com.twinklely.seata.samples.tcc.business.web;

import com.twinklely.seata.samples.tcc.business.service.BusinessService;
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
    public ResponseEntity<String> commit(@RequestParam(defaultValue = "10003") String userId){
        businessService.commit(userId);
        return ResponseEntity.ok("commit");
    }
}

