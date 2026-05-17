package nurul.com.order_service.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import nurul.com.order_service.model.Order;

@Service
public class OrderPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    public void sendOrderToQueue(Order order) {
        rabbitTemplate.convertAndSend(exchange, routingKey, order);
        System.out.println("Order terkirim ke RabbitMQ: " + order);
    }
}