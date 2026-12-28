export interface UnreadPruneDaysParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface UnreadPruneDaysReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'days';
}

/**
 * Keeps notification tray queries snappy and bounded.
 */
export function verifyUnreadPruneDays(params: UnreadPruneDaysParams): UnreadPruneDaysReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid unread_prune_days_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 7 && normalizedValue <= 90,
    ceilingMargin: Number((90 - normalizedValue).toFixed(2)),
    unit: 'days',
  };
}
