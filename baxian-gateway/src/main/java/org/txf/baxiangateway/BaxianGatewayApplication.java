package org.txf.baxiangateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class BaxianGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(BaxianGatewayApplication.class, args);
        log.info("网关启动成功.");
    }
}
