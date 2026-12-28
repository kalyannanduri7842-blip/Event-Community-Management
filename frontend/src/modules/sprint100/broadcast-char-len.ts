export interface BroadcastCharLenParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface BroadcastCharLenReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'chars';
}

/**
 * Ensures crisp mobile lock-screen readability.
 */
export function verifyBroadcastCharLen(params: BroadcastCharLenParams): BroadcastCharLenReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid broadcast_char_len_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 10 && normalizedValue <= 240,
    ceilingMargin: Number((240 - normalizedValue).toFixed(2)),
    unit: 'chars',
  };
}
