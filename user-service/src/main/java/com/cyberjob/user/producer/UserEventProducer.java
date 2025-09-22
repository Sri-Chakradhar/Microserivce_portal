package com.cyberjob.user.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.cyberjob.user.config.RabbitMQConfig.*;
import com.cyberjob.user.dto.UserDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserEventProducer {
    
    private final RabbitTemplate rabbitTemplate;

    public void sendUserCreated(UserDTO userdto){
        rabbitTemplate.convertAndSend(USER_EXCHANGE, USER_ROUTING_KEY, userdto);
    }

    public void sendUserDeleted(Long userId){
        rabbitTemplate.convertAndSend(USER_EXCHANGE,USER_QUEUE, "User Deleted" + userId);
    }
}
