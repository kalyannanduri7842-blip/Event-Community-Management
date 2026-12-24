package com.eventsphere.sprint26;

import java.util.Objects;

public final class MealVoucherEligPolicyRule {

    public record MealVoucherEligVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public MealVoucherEligVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for MealVoucherElig");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 4 && adjusted <= 16;
        double delta = Math.round((16 - adjusted) * 100.0) / 100.0;
        return new MealVoucherEligVerdict(targetId.trim(), adjusted, ok, delta, "hours");
    }
}
