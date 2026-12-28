export interface CancelFeeSlabParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface CancelFeeSlabReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_fee';
}

/**
 * Keeps attendee refund deductions transparent.
 */
export function verifyCancelFeeSlab(params: CancelFeeSlabParams): CancelFeeSlabReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid cancel_fee_slab_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 15,
    ceilingMargin: Number((15 - normalizedValue).toFixed(2)),
    unit: 'pct_fee',
  };
}
