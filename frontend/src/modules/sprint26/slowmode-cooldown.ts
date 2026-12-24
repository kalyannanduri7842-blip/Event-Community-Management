export interface SlowmodeCooldownRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface SlowmodeCooldownVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'seconds';
}

/**
 * Smooths live keynote chat floods with 3s-60s slow mode.
 */
export function checkSlowmodeCooldown(req: SlowmodeCooldownRequest): SlowmodeCooldownVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid slowmode_cooldown_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 3 && adjustedValue <= 60,
    remainingBuffer: Number((60 - adjustedValue).toFixed(2)),
    unit: 'seconds',
  };
}
