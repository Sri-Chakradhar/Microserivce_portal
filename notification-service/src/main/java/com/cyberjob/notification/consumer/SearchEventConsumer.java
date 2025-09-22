package com.cyberjob.notification.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.cyberjob.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SearchEventConsumer {

    public final NotificationService notificationService;

    @RabbitListener(queues = "search.queue")
    public void consumeMessage(Object payload) {
        System.out.println(payload);
        notificationService.logNotification(payload);
    }
}
