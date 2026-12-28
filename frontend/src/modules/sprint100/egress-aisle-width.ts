export interface EgressAisleWidthParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface EgressAisleWidthReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'cm';
}

/**
 * Enforces campus safety minimum 180cm aisle clear.
 */
export function verifyEgressAisleWidth(params: EgressAisleWidthParams): EgressAisleWidthReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid egress_aisle_width_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 180 && normalizedValue <= 600,
    ceilingMargin: Number((600 - normalizedValue).toFixed(2)),
    unit: 'cm',
  };
}
