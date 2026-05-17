package nurul.com.notification_service;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nurul.com.notification_service.model.OrderMessage;

@Service
public class OrderConsumer {

    @Autowired
    private EmailService emailService;

    @RabbitListener(queues = "${rabbitmq.queue.order}")
    public void consumeOrder(OrderMessage order) {
        System.out.println("Order diterima dari RabbitMQ: " + order);
        emailService.sendOrderEmail(order);
    }
}
