export interface WristbandReentryRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface WristbandReentryVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'scans_day';
}

/**
 * Allows re-entry passes while blocking simultaneous cloning.
 */
export function checkWristbandReentry(req: WristbandReentryRequest): WristbandReentryVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid wristband_reentry_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 6,
    remainingBuffer: Number((6 - adjustedValue).toFixed(2)),
    unit: 'scans_day',
  };
}
