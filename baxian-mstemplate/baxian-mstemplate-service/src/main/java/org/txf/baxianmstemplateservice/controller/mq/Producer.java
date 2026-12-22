package org.txf.baxianmstemplateservice.controller.mq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.txf.baxianmstemplateservice.dto.MessageDTO;

@Component
public class Producer {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    public void produceMsg(MessageDTO messageDTO) {
        rabbitTemplate.convertAndSend("testQueue", messageDTO);
    }
}
