package com.pps.schools.repository;

import com.pps.schools.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    // Get messages between two users (both directions)
    List<ChatMessage> findBySenderIdAndReceiverIdOrderBySentAtAsc(Long senderId, Long receiverId);

    // Get unread messages for a user
    List<ChatMessage> findByReceiverIdAndIsReadFalse(Long receiverId);

    // Get recent conversations for a user (for chat list)
    @Query("SELECT m FROM ChatMessage m WHERE m.schoolId = :schoolId " +
            "AND (m.senderId = :userId OR m.receiverId = :userId) " +
            "ORDER BY m.sentAt DESC")
    List<ChatMessage> findRecentConversations(Long userId, Long schoolId);

    // Mark a message as read
    @Modifying
    @Transactional
    @Query("UPDATE ChatMessage m SET m.isRead = true WHERE m.messageId = :messageId")
    void markAsRead(Long messageId);
}



