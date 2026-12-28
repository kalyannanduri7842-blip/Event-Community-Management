export interface BulkDeptDiscountParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface BulkDeptDiscountReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_disc';
}

/**
 * Preserves break-even margin on subsidized bundles.
 */
export function verifyBulkDeptDiscount(params: BulkDeptDiscountParams): BulkDeptDiscountReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid bulk_dept_discount_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 35,
    ceilingMargin: Number((35 - normalizedValue).toFixed(2)),
    unit: 'pct_disc',
  };
}
