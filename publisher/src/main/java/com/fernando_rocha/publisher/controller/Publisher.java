package com.fernando_rocha.publisher.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fernando_rocha.publisher.model.User;
import com.fernando_rocha.publisher.service.PublisherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class Publisher {

    @Value("${rabbitmq.queuename}")
    private String queueName;

    @Autowired
    private PublisherService publisherService;

    @PostMapping("/publish/text")
    public void publishText(@RequestBody String text) {
        System.out.println(text);
        publisherService.publishTextMessage(text, queueName);
    }

    @PostMapping("/publish/user")
    public void publishUser(@RequestBody User user) {
        publisherService.publishUser(user, queueName);
    }

}
