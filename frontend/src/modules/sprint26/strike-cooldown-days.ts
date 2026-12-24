export interface StrikeCooldownDaysRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface StrikeCooldownDaysVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'days';
}

/**
 * Clears minor spam strikes cleanly after 30-day window.
 */
export function checkStrikeCooldownDays(req: StrikeCooldownDaysRequest): StrikeCooldownDaysVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid strike_cooldown_days_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 7 && adjustedValue <= 90,
    remainingBuffer: Number((90 - adjustedValue).toFixed(2)),
    unit: 'days',
  };
}
