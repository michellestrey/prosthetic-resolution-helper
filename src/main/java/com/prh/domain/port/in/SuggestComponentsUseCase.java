package com.prh.domain.port.in;

import com.prh.domain.model.ChatResult;

public interface SuggestComponentsUseCase {
    ChatResult suggest(String userMessage);
}
