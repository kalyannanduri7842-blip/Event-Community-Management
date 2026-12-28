package com.eventsphere.sprint100;

import java.util.Objects;

public final class PosterContrastWcagValidator {

    public record PosterContrastWcagOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public PosterContrastWcagOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for PosterContrastWcag");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 4.5 && normalized <= 21;
        double margin = Math.round((21 - normalized) * 100.0) / 100.0;
        return new PosterContrastWcagOutcome(subjectId.trim(), normalized, ok, margin, "contrast_x");
    }
}
