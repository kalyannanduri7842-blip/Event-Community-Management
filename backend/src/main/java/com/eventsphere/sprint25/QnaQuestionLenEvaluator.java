package com.eventsphere.sprint25;

import java.util.Objects;

public final class QnaQuestionLenEvaluator {

    public record QnaQuestionLenAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public QnaQuestionLenAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for QnaQuestionLen");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 15 && effective <= 280;
        double margin = Math.round((280 - effective) * 100.0) / 100.0;
        return new QnaQuestionLenAssessment(referenceId.trim(), effective, compliant, margin, "chars");
    }
}
