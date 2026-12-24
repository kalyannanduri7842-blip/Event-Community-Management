export interface ChargebackReserveRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface ChargebackReserveVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pct_hold';
}

/**
 * Reserves temporary dispute buffer on paid summits.
 */
export function checkChargebackReserve(req: ChargebackReserveRequest): ChargebackReserveVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid chargeback_reserve_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 2 && adjustedValue <= 10,
    remainingBuffer: Number((10 - adjustedValue).toFixed(2)),
    unit: 'pct_hold',
  };
}
