package com.cyberjob.notification.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import com.cyberjob.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;

import static com.cyberjob.notification.config.RabbitMQConfig.USER_QUEUE;;

@Component
@RequiredArgsConstructor
public class UserEventConsumer {
    
    private final NotificationService notificationService;

    @RabbitListener(queues = USER_QUEUE)
    public void consumeMessage(Object message){
        System.out.println("Received Message from User Service: "+ message);
        notificationService.sendNotification(message);
    }
}
