
package com.prh.domain.model;

import java.util.List;

public record ChatResult(
        ResultStatus status,
        String message,
        List<ProstheticComponent> suggestions,
        ConversationContext context
) {

    public static ChatResult of(ResultStatus status, String message) {
        return new ChatResult(status, message, List.of(), null);
    }

    public static ChatResult of(
            ResultStatus status,
            String message,
            ConversationContext context
    ) {
        return new ChatResult(status, message, List.of(), context);
    }
}
