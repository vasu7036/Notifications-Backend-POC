package com.poc.notifications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateNotificationRequest {

    @NotNull(message = "Recipient user ID is required")
    private Long recipientUserId;

    @NotNull(message = "Sender user ID is required")
    private Long senderUserId;

    // Allowed values: TASK_ASSIGNED, TASK_COMPLETED, DUE_DATE_REMINDER, COMMENT_MENTION
    @NotBlank(message = "Type is required")
    @Pattern(
        regexp = "TASK_ASSIGNED|TASK_COMPLETED|DUE_DATE_REMINDER|COMMENT_MENTION",
        message = "Type must be one of: TASK_ASSIGNED, TASK_COMPLETED, DUE_DATE_REMINDER, COMMENT_MENTION"
    )
    private String type;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
}
