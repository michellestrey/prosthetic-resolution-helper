package com.prh.domain.port.out;

import com.prh.domain.model.CaseQuery;

/** Turns free text into a structured query. The model never decides the answer. */
public interface QueryInterpreterPort {
    CaseQuery interpret(String userMessage);
}
