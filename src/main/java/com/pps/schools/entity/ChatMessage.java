package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long messageId;

    private Long schoolId;

    private Long senderId;      // Teacher or Parent
    private Long receiverId;    // The other person

    private String message;
    private LocalDateTime sentAt;

    private boolean isRead = false;

    private Long studentId;     // Optional: Link message to a specific child

    public void setIsRead(boolean b) {
    }
}

