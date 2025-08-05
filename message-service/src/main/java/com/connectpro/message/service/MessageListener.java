package com.connectpro.message.service;

import com.connectpro.message.model.Message;
import com.connectpro.chat.model.MessageEvent;
import com.connectpro.message.repository.MessageRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageListener {

    private final MessageRepository repository;

    public MessageListener(MessageRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${chat.topic:chat-messages}", groupId = "message-service", containerFactory = "kafkaListenerContainerFactory")
    public void handle(MessageEvent event) {
        Message msg = new Message(null, event.getChatId(), event.getSenderId(), event.getBody(), java.time.LocalDateTime.now());
        repository.save(msg);
    }
}
