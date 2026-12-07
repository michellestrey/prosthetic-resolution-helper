package com.prh.domain.model;

public record ConversationContext(int turns, CaseQuery partialCase) {

    public static final int MAX_TURNS = 4;

    public static ConversationContext empty() {
        return new ConversationContext(0, new CaseQuery(false, null, null, null, null));
    }

    public ConversationContext advance(CaseQuery latest) {
        return new ConversationContext(turns + 1, partialCase.mergeWith(latest));
    }

    public boolean limitReached() {
        return turns >= MAX_TURNS;
    }
}