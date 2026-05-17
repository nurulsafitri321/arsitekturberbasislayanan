package com.nurul.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {
    @RabbitListener(queues = "myQueue")
    public void receiceMessage(String message) {
        System.out.println("Received: " + message);
    }
}
