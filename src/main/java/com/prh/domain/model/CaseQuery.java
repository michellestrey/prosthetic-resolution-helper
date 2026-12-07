package com.prh.domain.model;

/**
 * Structured version of the professional's question. Null fields mean "not
 * informed".
 */
public record CaseQuery(boolean inScope, String implantSystem, Double diameterMm, // TODO: not used in matching yet
		Double gingivalHeightMm, ProsthesisType prosthesisType) {

	public CaseQuery mergeWith(CaseQuery latest) {
		return new CaseQuery(latest.inScope(), latest.implantSystem() != null ? latest.implantSystem() : implantSystem,
				latest.diameterMm() != null ? latest.diameterMm() : diameterMm,
				latest.gingivalHeightMm() != null ? latest.gingivalHeightMm() : gingivalHeightMm,
				latest.prosthesisType() != null ? latest.prosthesisType() : prosthesisType);

	}
}
