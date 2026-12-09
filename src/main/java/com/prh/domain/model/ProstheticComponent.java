package com.prh.domain.model;

/**
 * Catalog entry for one prosthetic component.
 * Optional fields are null when the catalog does not state them.
 */
public record ProstheticComponent(
        String code,
        String name,
        String category,          // ABUTMENT, SCANBODY, IMPRESSION, ANALOG, BURNOUT_CYLINDER, SCREW...
        String platform,          // RN
        String restoration,       // SCREW_RETAINED, CEMENTED, SCREW_OR_CEMENTED
        String level,             // IMPLANT_LEVEL, ABUTMENT_LEVEL
        Double abutmentHeightMm,
        Double diameterMm,
        Integer angulationDeg,
        String angleVariant,      // A or B (angled abutments)
        String unitType,          // SINGLE, MULTIPLE, SINGLE_OR_MULTIPLE
        Integer torqueNcm,        // N.cm, as in the catalog
        String workflow,          // CONVENTIONAL, DIGITAL
        String impressionTray,    // OPEN, CLOSED
        String notes,
        String source,
        boolean verified) {
}