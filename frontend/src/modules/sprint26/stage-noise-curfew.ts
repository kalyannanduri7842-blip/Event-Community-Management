export interface StageNoiseCurfewRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface StageNoiseCurfewVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'dBA';
}

/**
 * Enforces municipal 75 dBA evening sound cap during concerts.
 */
export function checkStageNoiseCurfew(req: StageNoiseCurfewRequest): StageNoiseCurfewVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid stage_noise_curfew_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 35 && adjustedValue <= 75,
    remainingBuffer: Number((75 - adjustedValue).toFixed(2)),
    unit: 'dBA',
  };
}
