package com.eventsphere.sprint26;

import java.util.Objects;

public final class ArchiveRetentionPolicyRule {

    public record ArchiveRetentionVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public ArchiveRetentionVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for ArchiveRetention");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 365 && adjusted <= 2555;
        double delta = Math.round((2555 - adjusted) * 100.0) / 100.0;
        return new ArchiveRetentionVerdict(targetId.trim(), adjusted, ok, delta, "days");
    }
}
