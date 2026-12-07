package com.prh.domain.model;

/** Catalog entry. Placeholder model: refine once the domain entities are defined. */
public record ProstheticComponent(
        String code,
        String name,
        String implantSystem,
        double minGingivalHeightMm,
        double maxGingivalHeightMm,
        ProsthesisType prosthesisType) {
}
