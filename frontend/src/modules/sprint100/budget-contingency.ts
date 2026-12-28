export interface BudgetContingencyParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface BudgetContingencyReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_res';
}

/**
 * Prevents last-minute AV/vendor cost overruns.
 */
export function verifyBudgetContingency(params: BudgetContingencyParams): BudgetContingencyReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid budget_contingency_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 10 && normalizedValue <= 30,
    ceilingMargin: Number((30 - normalizedValue).toFixed(2)),
    unit: 'pct_res',
  };
}
