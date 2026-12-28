package com.eventsphere.sprint100;

import java.util.Objects;

public final class BadgePrintDpiValidator {

    public record BadgePrintDpiOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public BadgePrintDpiOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for BadgePrintDpi");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 300 && normalized <= 1200;
        double margin = Math.round((1200 - normalized) * 100.0) / 100.0;
        return new BadgePrintDpiOutcome(subjectId.trim(), normalized, ok, margin, "dpi");
    }
}
