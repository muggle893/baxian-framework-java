package org.txf.baxiangateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @RequestMapping("/test")
    public String test() {
        throw new RuntimeException("网关服务发生RuntimeException测试.");
    }

    @RequestMapping("/test2")
    public String test2() {
        return "hhh";
    }
}
