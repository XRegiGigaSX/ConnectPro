package com.connectpro.chat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ChatMemberId implements Serializable {
    @Column(name = "chat_id")
    private Long chatId;

    @Column(name = "user_id")
    private Long userId;
}
