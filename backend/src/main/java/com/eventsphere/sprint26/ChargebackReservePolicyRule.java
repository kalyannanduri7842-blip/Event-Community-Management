package com.eventsphere.sprint26;

import java.util.Objects;

public final class ChargebackReservePolicyRule {

    public record ChargebackReserveVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public ChargebackReserveVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for ChargebackReserve");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 2 && adjusted <= 10;
        double delta = Math.round((10 - adjusted) * 100.0) / 100.0;
        return new ChargebackReserveVerdict(targetId.trim(), adjusted, ok, delta, "pct_hold");
    }
}
