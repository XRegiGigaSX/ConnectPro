package com.connectpro.chat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageEvent {
    private Long chatId;
    private Long senderId;
    private String body;
    private Long timestamp;
}
