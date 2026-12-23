export interface CartHoldTimeoutInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface CartHoldTimeoutResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'seconds';
}

/**
 * Bounds temporary inventory locks cleanly under 10 minutes.
 */
export function evaluateCartHoldTimeout(input: CartHoldTimeoutInput): CartHoldTimeoutResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite cart_hold_timeout_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 60 && effectiveValue <= 600;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((600 - effectiveValue).toFixed(2)),
    unit: 'seconds',
  };
}
