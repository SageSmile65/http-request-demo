package com.engineeringdigest.http_request_demo.listener;

import com.engineeringdigest.http_request_demo.configuration.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationListener {

    @RabbitListener(queues = RabbitMQConfig.NOTIFICATION_QUEUE)
    public void handleCreationEvent(String message) {
        log.info("[NotificationListener] Received notification event: {}",message);
    }
}
