export interface PowerKvaHeadroomParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface PowerKvaHeadroomReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_kva';
}

/**
 * Keeps temporary festival generator load under 80%.
 */
export function verifyPowerKvaHeadroom(params: PowerKvaHeadroomParams): PowerKvaHeadroomReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid power_kva_headroom_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 10 && normalizedValue <= 80,
    ceilingMargin: Number((80 - normalizedValue).toFixed(2)),
    unit: 'pct_kva',
  };
}
