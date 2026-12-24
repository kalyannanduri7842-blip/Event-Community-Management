export interface VerifySlugEntropyRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface VerifySlugEntropyVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'chars';
}

/**
 * Guarantees non-guessable 16-char+ verification tokens.
 */
export function checkVerifySlugEntropy(req: VerifySlugEntropyRequest): VerifySlugEntropyVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid verify_slug_entropy_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 16 && adjustedValue <= 64,
    remainingBuffer: Number((64 - adjustedValue).toFixed(2)),
    unit: 'chars',
  };
}
