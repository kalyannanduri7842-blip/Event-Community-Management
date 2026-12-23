package com.eventsphere.sprint25;

import java.util.Objects;

public final class WsRoomFanoutEvaluator {

    public record WsRoomFanoutAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public WsRoomFanoutAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for WsRoomFanout");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 1 && effective <= 2000;
        double margin = Math.round((2000 - effective) * 100.0) / 100.0;
        return new WsRoomFanoutAssessment(referenceId.trim(), effective, compliant, margin, "sockets");
    }
}
