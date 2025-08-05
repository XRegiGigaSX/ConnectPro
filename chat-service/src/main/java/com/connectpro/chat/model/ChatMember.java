package com.connectpro.chat.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "chat_members")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMember {
    @EmbeddedId
    private ChatMemberId id;

    private String role; // OWNER, ADMIN, MEMBER

    private LocalDateTime joinedAt = LocalDateTime.now();
}
