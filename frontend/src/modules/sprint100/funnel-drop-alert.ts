export interface FunnelDropAlertParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface FunnelDropAlertReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_drop';
}

/**
 * Surfaces broken coupon or UX friction promptly.
 */
export function verifyFunnelDropAlert(params: FunnelDropAlertParams): FunnelDropAlertReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid funnel_drop_alert_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 35,
    ceilingMargin: Number((35 - normalizedValue).toFixed(2)),
    unit: 'pct_drop',
  };
}
