package com.poc.notifications;

import com.poc.notifications.model.Notification;
import com.poc.notifications.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final NotificationRepository repo;

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        // Seed sample notifications for user 1 (the logged-in dev)
        List<Notification> seeds = List.of(
            Notification.builder()
                .recipientUserId(1L).senderUserId(2L)
                .type("TASK_ASSIGNED")
                .title("Arun assigned you a task")
                .description("Build login page – UI sprint Q2")
                .build(),
            Notification.builder()
                .recipientUserId(1L).senderUserId(3L)
                .type("COMMENT_MENTION")
                .title("Priya mentioned you in a comment")
                .description("@you can you review the API schema?")
                .build(),
            Notification.builder()
                .recipientUserId(1L).senderUserId(99L)
                .type("DUE_DATE_REMINDER")
                .title("Task due tomorrow")
                .description("Integrate payment gateway")
                .build(),
            Notification.builder()
                .recipientUserId(1L).senderUserId(4L)
                .type("TASK_COMPLETED")
                .title("Task marked complete")
                .description("Design system documentation")
                .build(),
            Notification.builder()
                .recipientUserId(1L).senderUserId(2L)
                .type("TASK_ASSIGNED")
                .title("Ravi assigned you a task")
                .description("Fix bug #204 in checkout flow")
                .build()
        );

        repo.saveAll(seeds);
        log.info("Seeded {} sample notifications", seeds.size());
    }
}
