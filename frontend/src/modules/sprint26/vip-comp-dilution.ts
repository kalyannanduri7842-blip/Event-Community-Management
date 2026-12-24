export interface VipCompDilutionRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface VipCompDilutionVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pct_comp';
}

/**
 * Guards box-office yield by capping unpaid comp passes.
 */
export function checkVipCompDilution(req: VipCompDilutionRequest): VipCompDilutionVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid vip_comp_dilution_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 0 && adjustedValue <= 12,
    remainingBuffer: Number((12 - adjustedValue).toFixed(2)),
    unit: 'pct_comp',
  };
}
