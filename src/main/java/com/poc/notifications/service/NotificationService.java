package com.poc.notifications.service;

import com.poc.notifications.dto.CreateNotificationRequest;
import com.poc.notifications.dto.NotificationResponse;
import com.poc.notifications.model.Notification;
import com.poc.notifications.repository.NotificationRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    // ── Create ────────────────────────────────────────────────────────────────

    public NotificationResponse createNotification(CreateNotificationRequest request) {
        log.info("Creating notification of type [{}] for user [{}]", request.getType(), request.getRecipientUserId());

        Notification notification = Notification.builder()
                .recipientUserId(request.getRecipientUserId())
                .senderUserId(request.getSenderUserId())
                .type(request.getType())
                .title(request.getTitle())
                .description(request.getDescription())
                .build();

        Notification saved = notificationRepository.save(notification);
        log.info("Notification created with id [{}]", saved.getId());
        return toResponse(saved);
    }

    // ── Read ──────────────────────────────────────────────────────────────────

    public List<NotificationResponse> getAllForUser(Long userId) {
        log.info("Fetching all notifications for user [{}]", userId);
        return notificationRepository
                .findByRecipientUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<NotificationResponse> getUnreadForUser(Long userId) {
        log.info("Fetching unread notifications for user [{}]", userId);
        return notificationRepository
                .findByRecipientUserIdAndReadFalseOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<NotificationResponse> getByTypeForUser(Long userId, String type) {
        log.info("Fetching notifications of type [{}] for user [{}]", type, userId);
        return notificationRepository
                .findByRecipientUserIdAndTypeOrderByCreatedAtDesc(userId, type)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public long getUnreadCount(Long userId) {
        long count = notificationRepository.countByRecipientUserIdAndReadFalse(userId);
        log.info("Unread count for user [{}] = {}", userId, count);
        return count;
    }

    // ── Mark Read ─────────────────────────────────────────────────────────────

    @Transactional
    public NotificationResponse markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found: " + notificationId));

        if (!notification.isRead()) {
            notification.setRead(true);
            notificationRepository.save(notification);
            log.info("Notification [{}] marked as read", notificationId);
        }
        return toResponse(notification);
    }

    @Transactional
    public int markAllAsRead(Long userId) {
        int updated = notificationRepository.markAllReadByUserId(userId);
        log.info("Marked [{}] notifications as read for user [{}]", updated, userId);
        return updated;
    }

    // ── Delete ────────────────────────────────────────────────────────────────

//    public void deleteNotification(Long notificationId) {
//        if (!notificationRepository.existsById(notificationId)) {
//            throw new EntityNotFoundException("Notification not found: " + notificationId);
//        }
//        notificationRepository.deleteById(notificationId);
//        log.info("Notification [{}] deleted", notificationId);
//    }



    // ── Mapper ────────────────────────────────────────────────────────────────

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .recipientUserId(n.getRecipientUserId())
                .senderUserId(n.getSenderUserId())
                .type(n.getType())
                .title(n.getTitle())
                .description(n.getDescription())
                .read(n.isRead())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
