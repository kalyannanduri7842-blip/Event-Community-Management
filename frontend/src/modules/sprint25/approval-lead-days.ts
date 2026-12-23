export interface ApprovalLeadDaysInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface ApprovalLeadDaysResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'days';
}

/**
 * Requires organizers to submit schedules >=3 days prior.
 */
export function evaluateApprovalLeadDays(input: ApprovalLeadDaysInput): ApprovalLeadDaysResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite approval_lead_days_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 3 && effectiveValue <= 180;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((180 - effectiveValue).toFixed(2)),
    unit: 'days',
  };
}
