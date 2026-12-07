package com.prh.domain.model;

/** Structured version of the professional's question. Null fields mean "not informed". */
public record CaseQuery(
        boolean inScope,
        String implantSystem,
        Double diameterMm,        // TODO: not used in matching yet
        Double gingivalHeightMm,
        ProsthesisType prosthesisType) {
}
