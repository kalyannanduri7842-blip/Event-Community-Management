export interface StompMsgLagMsParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface StompMsgLagMsReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'ms';
}

/**
 * Preserves snappy real-time auditorium chat delivery.
 */
export function verifyStompMsgLagMs(params: StompMsgLagMsParams): StompMsgLagMsReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid stomp_msg_lag_ms_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 1 && normalizedValue <= 120,
    ceilingMargin: Number((120 - normalizedValue).toFixed(2)),
    unit: 'ms',
  };
}
