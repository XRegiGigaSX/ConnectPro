package com.connectpro.chat.websocket;

import com.connectpro.chat.dto.ChatMessage;
import com.connectpro.chat.model.MessageEvent;
import com.connectpro.chat.service.MessageProducer;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.Instant;

@Controller
public class ChatWebSocketController {

    private final MessageProducer producer;
    private final SimpMessagingTemplate broker;

    public ChatWebSocketController(MessageProducer producer, SimpMessagingTemplate broker) {
        this.producer = producer;
        this.broker = broker;
    }

    @MessageMapping("/chat.send")
    public void handle(ChatMessage msg) {
        // 1. push to Kafka for persistence
        MessageEvent event = new MessageEvent(msg.getChatId(), msg.getSenderId(), msg.getBody(), Instant.now().toEpochMilli());
        producer.send(event);
        // 2. broadcast to subscribers
        broker.convertAndSend("/topic/chat/" + msg.getChatId(), msg);
    }
}
