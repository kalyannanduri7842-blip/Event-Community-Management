export interface TenantAuditGapParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface TenantAuditGapReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'hours';
}

/**
 * Ensures fast club event go-live turnaround.
 */
export function verifyTenantAuditGap(params: TenantAuditGapParams): TenantAuditGapReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid tenant_audit_gap_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 12,
    ceilingMargin: Number((12 - normalizedValue).toFixed(2)),
    unit: 'hours',
  };
}
