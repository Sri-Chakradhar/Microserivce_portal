package com.cyberjob.search.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitMQConfig {
    
    public static final String SEARCH_EXCHANGE = "search.exchange";
    public static final String SEARCH_QUEUE = "search.queue";
    public static final String SEARCH_ROUTING_KEY = "search.routingkey";

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(SEARCH_EXCHANGE);
    }

    @Bean
    public Queue queue(){
        return new Queue(SEARCH_QUEUE, true);
    }

    @Bean
    public Binding binding(TopicExchange exchange,Queue queue){
        return BindingBuilder.bind(queue).to(exchange).with(SEARCH_ROUTING_KEY);
    }
}
