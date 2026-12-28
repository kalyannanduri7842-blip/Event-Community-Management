package com.eventsphere.sprint100;

import java.util.Objects;

public final class CocurricularHrsValidator {

    public record CocurricularHrsOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public CocurricularHrsOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for CocurricularHrs");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 1 && normalized <= 120;
        double margin = Math.round((120 - normalized) * 100.0) / 100.0;
        return new CocurricularHrsOutcome(subjectId.trim(), normalized, ok, margin, "hours");
    }
}
