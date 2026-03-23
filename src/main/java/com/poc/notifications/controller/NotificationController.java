package com.poc.notifications.controller;

import com.poc.notifications.dto.ApiResponse;
import com.poc.notifications.dto.CreateNotificationRequest;
import com.poc.notifications.dto.NotificationResponse;
import com.poc.notifications.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * POST /api/v1/notifications
     * Create a new notification (called internally when an event occurs —
     * e.g. lead assigns a task to a team member).
     */
    @PostMapping
    public ResponseEntity<ApiResponse<NotificationResponse>> create(
            @Valid @RequestBody CreateNotificationRequest request) {

        NotificationResponse response = notificationService.createNotification(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Notification created", response));
    }

    /**
     * GET /api/v1/notifications?userId=1
     * Fetch all notifications for a user (latest first).
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getAll(
            @RequestParam Long userId) {

        List<NotificationResponse> list = notificationService.getAllForUser(userId);
        return ResponseEntity.ok(ApiResponse.ok("Notifications fetched", list));
    }

    /**
     * GET /api/v1/notifications/unread?userId=1
     * Fetch only unread notifications for a user.
     */
    @GetMapping("/unread")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getUnread(
            @RequestParam Long userId) {

        List<NotificationResponse> list = notificationService.getUnreadForUser(userId);
        return ResponseEntity.ok(ApiResponse.ok("Unread notifications fetched", list));
    }

    /**
     * GET /api/v1/notifications/unread/count?userId=1
     * Get total unread count for badge display on the frontend.
     */
    @GetMapping("/unread/count")
    public ResponseEntity<ApiResponse<Long>> getUnreadCount(
            @RequestParam Long userId) {

        long count = notificationService.getUnreadCount(userId);
        return ResponseEntity.ok(ApiResponse.ok("Unread count fetched", count));
    }

    /**
     * GET /api/v1/notifications/filter?userId=1&type=TASK_ASSIGNED
     * Fetch notifications filtered by type.
     * Types: TASK_ASSIGNED | TASK_COMPLETED | DUE_DATE_REMINDER | COMMENT_MENTION
     */
    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByType(
            @RequestParam Long userId,
            @RequestParam String type) {

        List<NotificationResponse> list = notificationService.getByTypeForUser(userId, type);
        return ResponseEntity.ok(ApiResponse.ok("Filtered notifications fetched", list));
    }

    /**
     * PATCH /api/v1/notifications/{id}/read
     * Mark a single notification as read.
     */
    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<NotificationResponse>> markRead(
            @PathVariable Long id) {

        NotificationResponse response = notificationService.markAsRead(id);
        return ResponseEntity.ok(ApiResponse.ok("Notification marked as read", response));
    }

    /**
     * PATCH /api/v1/notifications/read-all?userId=1
     * Mark all notifications as read for a user.
     */
    @PatchMapping("/read-all")
    public ResponseEntity<ApiResponse<Integer>> markAllRead(
            @RequestParam Long userId) {

        int updated = notificationService.markAllAsRead(userId);
        return ResponseEntity.ok(ApiResponse.ok(updated + " notifications marked as read", updated));
    }



}
