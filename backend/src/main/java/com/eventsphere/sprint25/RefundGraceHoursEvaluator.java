package com.eventsphere.sprint25;

import java.util.Objects;

public final class RefundGraceHoursEvaluator {

    public record RefundGraceHoursAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public RefundGraceHoursAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for RefundGraceHours");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 24 && effective <= 720;
        double margin = Math.round((720 - effective) * 100.0) / 100.0;
        return new RefundGraceHoursAssessment(referenceId.trim(), effective, compliant, margin, "hours_notice");
    }
}
