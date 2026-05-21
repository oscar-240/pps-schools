package com.pps.schools.controller;


import com.pps.schools.entity.ChatMessage;
import com.pps.schools.repository.ChatMessageRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;
    private final JwtUtil jwtUtil;

    public ChatController(ChatMessageRepository chatMessageRepository, JwtUtil jwtUtil) {
        this.chatMessageRepository = chatMessageRepository;
        this.jwtUtil = jwtUtil;
    }

    // Send Message
    @PostMapping("/send")
    public ResponseEntity<ChatMessage> sendMessage(
            @RequestBody ChatMessage message,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long senderId = jwtUtil.extractUserId(token);

        message.setSchoolId(schoolId);
        message.setSenderId(senderId);
        message.setSentAt(LocalDateTime.now());
        message.setIsRead(false);

        ChatMessage saved = chatMessageRepository.save(message);
        return ResponseEntity.ok(saved);
    }

    // Get Conversation with another user
    @GetMapping("/conversation/{otherUserId}")
    public ResponseEntity<List<ChatMessage>> getConversation(
            @PathVariable Long otherUserId,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long myUserId = jwtUtil.extractUserId(token);

        List<ChatMessage> messages = chatMessageRepository
                .findBySenderIdAndReceiverIdOrderBySentAtAsc(myUserId, otherUserId);

        messages.addAll(chatMessageRepository
                .findBySenderIdAndReceiverIdOrderBySentAtAsc(otherUserId, myUserId));

        messages.sort((a, b) -> a.getSentAt().compareTo(b.getSentAt()));

        return ResponseEntity.ok(messages);
    }

    // Get all recent conversations for current user
    @GetMapping("/conversations")
    public ResponseEntity<List<ChatMessage>> getMyConversations(
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long myUserId = jwtUtil.extractUserId(token);

        List<ChatMessage> conversations = chatMessageRepository
                .findRecentConversations(myUserId, schoolId);

        return ResponseEntity.ok(conversations);
    }
}

