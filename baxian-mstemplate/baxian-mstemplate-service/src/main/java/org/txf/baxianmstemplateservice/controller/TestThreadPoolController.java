package org.txf.baxianmstemplateservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxianmstemplateservice.service.TestThreadPoolService;

@RestController
@RequestMapping("/test/thread")
@Slf4j
public class TestThreadPoolController {
    @Autowired
    TestThreadPoolService testThreadPoolService;

    // 测试线程池获取现成的名字
    @RequestMapping("/t1")
    public void t1() {
        log.info("controller thread-name :{}",Thread.currentThread().getName());
        testThreadPoolService.info();
    }
}
