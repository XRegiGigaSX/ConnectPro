package com.connectpro.message.controller;

import com.connectpro.message.model.Message;
import com.connectpro.message.repository.MessageRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageRepository repository;

    public MessageController(MessageRepository repository) {
        this.repository = repository;
    }

    // GET /api/messages/chat/1?limit=50
    @GetMapping("/chat/{chatId}")
    public ResponseEntity<List<Message>> listByChat(@PathVariable("chatId") Long chatId,
                                                    @RequestParam(name = "limit", defaultValue = "50") int limit) {
        List<Message> msgs = repository.findByChatId(chatId,
                PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "createdAt")));
        return ResponseEntity.ok(msgs);
    }
}
