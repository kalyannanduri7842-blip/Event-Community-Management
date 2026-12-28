package com.eventsphere.sprint100;

import java.util.Objects;

public final class PowerKvaHeadroomValidator {

    public record PowerKvaHeadroomOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public PowerKvaHeadroomOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for PowerKvaHeadroom");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 10 && normalized <= 80;
        double margin = Math.round((80 - normalized) * 100.0) / 100.0;
        return new PowerKvaHeadroomOutcome(subjectId.trim(), normalized, ok, margin, "pct_kva");
    }
}
