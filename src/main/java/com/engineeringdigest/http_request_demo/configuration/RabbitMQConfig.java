package com.engineeringdigest.http_request_demo.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    private static final String EXCHANGE_NAME = "user.exchange";
    private static final String NOTIFICATION_QUEUE = "user.notification.queue";
    private static final String ANALYTICS_QUEUE = "user.analysis.queue";

    @Bean
    public TopicExchange userExchange() {
        TopicExchange topicExchange =  new TopicExchange(EXCHANGE_NAME);
        return topicExchange;
    }

    @Bean
    public Queue userNotificationQueue() {
        //durable means even if rabbitmq restarts the queue would still remain
        return new Queue(NOTIFICATION_QUEUE,true);
    }
    @Bean
    public Queue userAnalysisQueue() {
        return new Queue(ANALYTICS_QUEUE,true);
    }

    //binding rules are set up separately

    @Bean
    public Binding userNotificationBinding() {
        return BindingBuilder.bind(userNotificationQueue())
                .to(userExchange())
                .with("user.created");
    }

    @Bean
    public Binding userAnalysisBinding() {
        return BindingBuilder.bind(userAnalysisQueue())
                .to(userExchange())
                .with("user.#");
    }
}
