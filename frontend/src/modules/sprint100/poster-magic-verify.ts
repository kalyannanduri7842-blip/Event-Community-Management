export interface PosterMagicVerifyParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface PosterMagicVerifyReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'spoofs';
}

/**
 * Blocks spoofed executable payloads on image routes.
 */
export function verifyPosterMagicVerify(params: PosterMagicVerifyParams): PosterMagicVerifyReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid poster_magic_verify_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 0,
    ceilingMargin: Number((0 - normalizedValue).toFixed(2)),
    unit: 'spoofs',
  };
}
