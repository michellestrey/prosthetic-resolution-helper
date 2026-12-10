package com.prh.application;

import com.prh.domain.model.*;
import com.prh.domain.port.in.SuggestComponentsUseCase;
import com.prh.domain.port.out.ComponentCatalogPort;
import com.prh.domain.port.out.QueryInterpreterPort;
import java.util.ArrayList;
import java.util.List;

public class SuggestComponentsService implements SuggestComponentsUseCase {

    private static final String DISCLAIMER =
            " These are suggestions only; the final choice is the professional's responsibility.";

    private final QueryInterpreterPort interpreter;
    private final ComponentCatalogPort catalog;

    public SuggestComponentsService(QueryInterpreterPort interpreter, ComponentCatalogPort catalog) {
        this.interpreter = interpreter;
        this.catalog = catalog;
    }

    @Override
    public ChatResult suggest(String userMessage) {
        CaseQuery query;
        try {
            query = interpreter.interpret(userMessage);
        } catch (InterpreterUnavailableException e) {
            return ChatResult.of(ResultStatus.UNAVAILABLE, "The assistant is unavailable right now. Please try again later.");
        }

        if (!query.inScope()) {
            return ChatResult.of(ResultStatus.OUT_OF_SCOPE,
                    "I can only help choosing prosthetic components for Straumann implants.");
        }

        List<String> missing = new ArrayList<>();
      //  if (query.gingivalHeightMm() == null) missing.add("gingival height (mm)");
      //  if (query.prosthesisType() == null) missing.add("prosthesis type (screw-retained or cemented)");
        if (!missing.isEmpty()) {
            return ChatResult.of(ResultStatus.NEEDS_MORE_INFO, "Please inform: " + String.join(", ", missing) + ".");
        }

        List<ProstheticComponent> found = catalog.find(query);
        if (found.isEmpty()) {
            return ChatResult.of(ResultStatus.NOT_FOUND,
                    "No component found for this case. Please check the official catalog.");
        }
        return new ChatResult(ResultStatus.FOUND, "Found " + found.size() + " option(s)." + DISCLAIMER, found);
    }
}
