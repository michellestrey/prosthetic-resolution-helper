package com.prh.adapter.in.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prh.domain.model.ChatResult;
import com.prh.domain.model.ConversationContext;
import com.prh.domain.port.in.SuggestComponentsUseCase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api")
public class ChatController {

    public record ChatRequest(@NotBlank @Size(max = 500) String message,
    		  ConversationContext context) {}

    private final SuggestComponentsUseCase useCase;

    public ChatController(SuggestComponentsUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/chat")
    public ChatResult chat(@Valid @RequestBody ChatRequest request) {
    	ConversationContext context = request.context();
    	if (context == null) {
    		context = ConversationContext.empty();
    	}
    	
        return useCase.suggest(request.message(), context);
    }
}
