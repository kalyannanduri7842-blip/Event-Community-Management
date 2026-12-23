package com.eventsphere.sprint25;

import java.util.Objects;

public final class ApprovalLeadDaysEvaluator {

    public record ApprovalLeadDaysAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public ApprovalLeadDaysAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for ApprovalLeadDays");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 3 && effective <= 180;
        double margin = Math.round((180 - effective) * 100.0) / 100.0;
        return new ApprovalLeadDaysAssessment(referenceId.trim(), effective, compliant, margin, "days");
    }
}
