package org.txf.baxianmstemplateservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommondomain.contants.ResultCode;
import org.txf.baxiancommondomain.domain.R;
import org.txf.baxiancommondomain.exception.ServiceException;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/info")
    public String test(String msg) {
        return msg;
    }

    @RequestMapping("/info2")
    public R<Boolean> test2(boolean msg) {
        return R.ok(msg);
    }

    @RequestMapping("/info3")
    public String test3(String msg) {
        throw new RuntimeException();
    }

    @RequestMapping("/info4")
    public String test4(String msg) throws Exception {
        throw new Exception("发生异常");
    }

    @RequestMapping("/info5")
    public void test5() {
        throw new ServiceException(ResultCode.LOGIN_STATUS_OVERTIME);
    }
}
