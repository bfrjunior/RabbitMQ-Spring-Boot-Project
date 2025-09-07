package com.fernando_rocha.subscriber.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.fernando_rocha.subscriber.model.User;

@Service
public class SubscriberService {

    @RabbitListener(queues = "${rabbitmq.queuename}")
    public void receiveUser(User user) {
        System.out.println("Received user: " + user.getName() + " - " + user.getEmail());
    }
}
