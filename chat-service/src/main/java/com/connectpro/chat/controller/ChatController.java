package com.connectpro.chat.controller;

import com.connectpro.chat.dto.ChatCreateRequest;
import com.connectpro.chat.dto.MessageRequest;
import com.connectpro.chat.model.Chat;
import com.connectpro.chat.model.MessageEvent;
import com.connectpro.chat.repository.ChatRepository;
import com.connectpro.chat.service.MessageProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import com.connectpro.chat.repository.ChatMemberRepository;
import com.connectpro.chat.model.ChatMember;
import com.connectpro.chat.model.ChatMemberId;


import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatRepository chatRepository;
    private final ChatMemberRepository chatMemberRepository;
    private final MessageProducer producer;

    public ChatController(ChatRepository chatRepository, ChatMemberRepository chatMemberRepository, MessageProducer producer) {
        this.chatRepository = chatRepository;
        this.chatMemberRepository = chatMemberRepository;
        this.producer = producer;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Chat> create(@RequestBody ChatCreateRequest request) {
        Chat chat = new Chat();
        chat.setName(request.name());
        chat.setOwnerId(request.ownerId());
        chat = chatRepository.save(chat);
        final Long chatId = chat.getId();
        // owner as member
        chatMemberRepository.save(new ChatMember(new ChatMemberId(chatId, request.ownerId()), "OWNER", java.time.LocalDateTime.now()));
        // other members
        request.memberIds().forEach(uid -> {
            if (!uid.equals(request.ownerId())) {
                chatMemberRepository.save(new ChatMember(new ChatMemberId(chatId, uid), "MEMBER", java.time.LocalDateTime.now()));
            }
        });
        return ResponseEntity.ok(chat);
    }

    @PostMapping("/{chatId}/messages")
    public ResponseEntity<String> sendMessage(@PathVariable("chatId") Long chatId, @RequestBody MessageRequest req) {
        if (!chatRepository.existsById(chatId)) {
            return ResponseEntity.notFound().build();
        }
        MessageEvent event = new MessageEvent(chatId, req.senderId(), req.body(), Instant.now().toEpochMilli());
        producer.send(event);
        return ResponseEntity.ok("sent");
    }

    @GetMapping
    public List<Chat> list() {
        return chatRepository.findAll();
    }
}
