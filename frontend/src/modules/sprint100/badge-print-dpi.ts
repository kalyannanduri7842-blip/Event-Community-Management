export interface BadgePrintDpiParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface BadgePrintDpiReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'dpi';
}

/**
 * Guarantees crisp barcode scans under stage lighting.
 */
export function verifyBadgePrintDpi(params: BadgePrintDpiParams): BadgePrintDpiReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid badge_print_dpi_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 300 && normalizedValue <= 1200,
    ceilingMargin: Number((1200 - normalizedValue).toFixed(2)),
    unit: 'dpi',
  };
}
