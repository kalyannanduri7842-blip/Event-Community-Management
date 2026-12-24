export interface MealVoucherEligRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface MealVoucherEligVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'hours';
}

/**
 * Unlocks volunteer canteen vouchers after 4 duty hours.
 */
export function checkMealVoucherElig(req: MealVoucherEligRequest): MealVoucherEligVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid meal_voucher_elig_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 4 && adjustedValue <= 16,
    remainingBuffer: Number((16 - adjustedValue).toFixed(2)),
    unit: 'hours',
  };
}
