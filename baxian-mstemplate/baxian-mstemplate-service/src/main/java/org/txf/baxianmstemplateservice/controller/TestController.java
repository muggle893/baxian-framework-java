package org.txf.baxianmstemplateservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @RequestMapping("/info")
    public String test() {
        return "test success.";
    }
}
