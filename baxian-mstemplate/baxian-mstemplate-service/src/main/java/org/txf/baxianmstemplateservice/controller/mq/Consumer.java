package org.txf.baxianmstemplateservice.controller.mq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.txf.baxianmstemplateservice.dto.MessageDTO;

@Component
public class Consumer {
    @RabbitListener(queues = "testQueue")
    public void listenerQueue(MessageDTO messageDTO){
        System.out.println("收到消息为: " + messageDTO);
        System.out.println(MessageDTO.class);
    }
}