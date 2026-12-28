package com.eventsphere.sprint100;

import java.util.Objects;

public final class SessionBufferMinValidator {

    public record SessionBufferMinOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public SessionBufferMinOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for SessionBufferMin");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 10 && normalized <= 30;
        double margin = Math.round((30 - normalized) * 100.0) / 100.0;
        return new SessionBufferMinOutcome(subjectId.trim(), normalized, ok, margin, "minutes");
    }
}
