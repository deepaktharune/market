package com.contus.applicationn;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class LoginListener {

    @RabbitListener(queues = "new_queue")
    public void receive(String email) {
        System.out.println("Received: " + email);
    }
}