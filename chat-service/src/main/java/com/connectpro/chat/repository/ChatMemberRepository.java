package com.connectpro.chat.repository;

import com.connectpro.chat.model.ChatMember;
import com.connectpro.chat.model.ChatMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMemberRepository extends JpaRepository<ChatMember, ChatMemberId> {
    List<ChatMember> findByIdUserId(Long userId);
    List<ChatMember> findByIdChatId(Long chatId);
    boolean existsByIdChatIdAndIdUserId(Long chatId, Long userId);
}
