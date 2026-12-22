package org.txf.baxianmstemplateservice.controller;


import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommondomain.domain.R;
import org.txf.baxianmstemplateservice.controller.mq.Consumer;
import org.txf.baxianmstemplateservice.controller.mq.Producer;
import org.txf.baxianmstemplateservice.dto.MessageDTO;

@RestController
@RequestMapping("/test/mq")
public class TestRabbitMQConfig {
    @Autowired
    Producer producer;
    @Autowired
    Consumer consumer;
    // 声明一个队列
    @Bean("testQueue")
    public Queue workQueue() {
        Queue testQueue = QueueBuilder.durable("testQueue").build();
        return testQueue;
    }

    @RequestMapping("/conf")
    public R<Void> testconf() {
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setType("系统");
        messageDTO.setDesc("请您尽快完成系统升级");
        producer.produceMsg(messageDTO);
        return R.ok();
    }
}
