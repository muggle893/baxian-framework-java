package org.txf.baxiangateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommondomain.contants.ResultCode;
import org.txf.baxiancommondomain.exception.ServiceException;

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

    // 测试ServiceException
    @RequestMapping("/test3")
    public void test3() {
        throw new ServiceException(ResultCode.INVALID_PARA);
    }
}
