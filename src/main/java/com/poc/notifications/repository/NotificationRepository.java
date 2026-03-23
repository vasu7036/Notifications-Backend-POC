package com.poc.notifications.repository;

import com.poc.notifications.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByRecipientUserIdOrderByCreatedAtDesc(Long recipientUserId);

    List<Notification> findByRecipientUserIdAndReadFalseOrderByCreatedAtDesc(Long recipientUserId);

    List<Notification> findByRecipientUserIdAndTypeOrderByCreatedAtDesc(Long recipientUserId, String type);

    // Count unread notifications for a user
    long countByRecipientUserIdAndReadFalse(Long recipientUserId);

    // Mark all unread as read for a user
    @Modifying
    @Query("UPDATE Notification n SET n.read = true WHERE n.recipientUserId = :userId AND n.read = false")
    int markAllReadByUserId(@Param("userId") Long userId);


}
