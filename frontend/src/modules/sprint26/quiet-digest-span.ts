export interface QuietDigestSpanRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface QuietDigestSpanVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'hours';
}

/**
 * Batches non-urgent reminders between 22:00 and 07:00.
 */
export function checkQuietDigestSpan(req: QuietDigestSpanRequest): QuietDigestSpanVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid quiet_digest_span_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 6 && adjustedValue <= 10,
    remainingBuffer: Number((10 - adjustedValue).toFixed(2)),
    unit: 'hours',
  };
}
