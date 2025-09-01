package com.example.notification.dto.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationMessage {
    @NotNull(message = "recipient cannot be null")
    private String recipient;

    @NotNull(message = "text cannot be null")
    private String text;

    @JsonProperty("is_html")
    private boolean isHtml;

    private String subject;
}
