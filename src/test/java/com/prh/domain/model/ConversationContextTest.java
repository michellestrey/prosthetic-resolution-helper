package com.prh.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConversationContextTest {

	private static final String RN = "TISSUE_LEVEL_RN";
	private static final String WN = "TISSUE_LEVEL_WN";

	private static CaseQuery query(String system, Double gingival, ProsthesisType type) {
		return new CaseQuery(true, system, null, gingival, type);
	}

	@Test
	void emptyContextStartsWithZeroTurns() {
		var ctx = ConversationContext.empty();
		assertEquals(0, ctx.turns());
		assertNull(ctx.partialCase().gingivalHeightMm());
	}

	@Test
	void advanceAddsOneTurnAndLeavesTheOriginalUntouched() {
		var ctx = ConversationContext.empty();
		var next = ctx.advance(query(RN, null, null));
		assertEquals(1, next.turns());
		assertEquals(0, ctx.turns());
	}

	@Test
	void knownFieldSurvivesWhenTheNewMessageDoesNotMentionIt() {
		var ctx = ConversationContext.empty().advance(query(RN, 2.0, null));
		var next = ctx.advance(query(null, null, ProsthesisType.SCREW_RETAINED));
		assertEquals(RN, next.partialCase().implantSystem());
		assertEquals(2.0, next.partialCase().gingivalHeightMm());
		assertEquals(ProsthesisType.SCREW_RETAINED, next.partialCase().prosthesisType());
	}

	@Test
	void newValueReplacesTheOldOne() {
		var ctx = ConversationContext.empty().advance(query(RN, 2.0, null));
		var next = ctx.advance(query(null, 4.0, null));
		assertEquals(4.0, next.partialCase().gingivalHeightMm());
	}

	@Test
	void newImplantSystemReplacesTheOldOne() {
		var ctx = ConversationContext.empty().advance(query(RN, 2.0, null));
		var next = ctx.advance(query(WN, null, null));
		assertEquals(WN, next.partialCase().implantSystem());
	}

	@Test
	void limitIsReachedAtFourTurnsAndNotBefore() {
		var ctx = ConversationContext.empty();
		for (int i = 0; i < 3; i++) {
			ctx = ctx.advance(query(null, null, null));
		}
		assertFalse(ctx.limitReached());
		ctx = ctx.advance(query(null, null, null));
		assertTrue(ctx.limitReached());
	}
}