package com.prh.application;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.prh.domain.model.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class SuggestComponentsServiceTest {

	private static final ProstheticComponent COMPONENT = new ProstheticComponent(
	        "T-1", "Test", "ABUTMENT", "RN", "SCREW_RETAINED", "ABUTMENT_LEVEL",
	        null, null, null, null, null, null, null, null, null, null, false);
    private SuggestComponentsService service(CaseQuery interpreted) {
        return new SuggestComponentsService(msg -> interpreted, q -> List.of(COMPONENT));
    }

    @Test
    void outOfScopeQuestionGetsFixedAnswer() {
        var result = service(new CaseQuery(false, null, null, null, null)).suggest("what is the weather?");
        assertEquals(ResultStatus.OUT_OF_SCOPE, result.status());
    }

    @Test
    void missingFieldsAskTheUserInsteadOfGuessing() {
        var result = service(new CaseQuery(true, "BONE_LEVEL", 3.3, null, null)).suggest("implant 3.3");
        assertEquals(ResultStatus.NEEDS_MORE_INFO, result.status());
    }

    @Test
    void completeCaseReturnsSuggestions() {
        var query = new CaseQuery(true, "BONE_LEVEL", 3.3, 2.0, ProsthesisType.SCREW_RETAINED);
        var result = service(query).suggest("3.3 bone level, 2mm gingiva, screw-retained");
        assertEquals(ResultStatus.FOUND, result.status());
        assertEquals(1, result.suggestions().size());
    }

    @Test
    void modelDownReturnsUnavailable() {
        var service = new SuggestComponentsService(
                msg -> { throw new InterpreterUnavailableException("down", null); }, q -> List.of());
        assertEquals(ResultStatus.UNAVAILABLE, service.suggest("anything").status());
    }
}
