package com.poc.notifications.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {
    private Long id;
    private Long recipientUserId;
    private Long senderUserId;
    private String type;
    private String title;
    private String description;
    private boolean read;
    private LocalDateTime createdAt;
}
