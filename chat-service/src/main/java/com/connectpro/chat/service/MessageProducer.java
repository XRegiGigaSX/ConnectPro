package com.connectpro.chat.service;

import com.connectpro.chat.model.MessageEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    private final KafkaTemplate<String, MessageEvent> kafkaTemplate;
    private final String topic;

    public MessageProducer(KafkaTemplate<String, MessageEvent> kafkaTemplate,
                           @Value("${chat.topic:chat-messages}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(MessageEvent event) {
        kafkaTemplate.send(topic, event.getChatId().toString(), event);
    }
}