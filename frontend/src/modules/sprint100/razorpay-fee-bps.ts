export interface RazorpayFeeBpsParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface RazorpayFeeBpsReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'bps';
}

/**
 * Audits merchant processing cost reconciliation.
 */
export function verifyRazorpayFeeBps(params: RazorpayFeeBpsParams): RazorpayFeeBpsReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid razorpay_fee_bps_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 10 && normalizedValue <= 250,
    ceilingMargin: Number((250 - normalizedValue).toFixed(2)),
    unit: 'bps',
  };
}
