
package com.prh.domain.port.in;

import com.prh.domain.model.ChatResult;
import com.prh.domain.model.ConversationContext;

public interface SuggestComponentsUseCase {

    ChatResult suggest(String userMessage, ConversationContext context);

}
