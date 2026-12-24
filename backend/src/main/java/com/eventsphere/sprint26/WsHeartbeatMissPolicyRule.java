package com.eventsphere.sprint26;

import java.util.Objects;

public final class WsHeartbeatMissPolicyRule {

    public record WsHeartbeatMissVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public WsHeartbeatMissVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for WsHeartbeatMiss");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 15 && adjusted <= 90;
        double delta = Math.round((90 - adjusted) * 100.0) / 100.0;
        return new WsHeartbeatMissVerdict(targetId.trim(), adjusted, ok, delta, "seconds");
    }
}
