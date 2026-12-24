export interface CateringBufferPctRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface CateringBufferPctVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pct_buf';
}

/**
 * Sizes meal prep buffer cleanly between 5% and 20%.
 */
export function checkCateringBufferPct(req: CateringBufferPctRequest): CateringBufferPctVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid catering_buffer_pct_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 5 && adjustedValue <= 20,
    remainingBuffer: Number((20 - adjustedValue).toFixed(2)),
    unit: 'pct_buf',
  };
}
