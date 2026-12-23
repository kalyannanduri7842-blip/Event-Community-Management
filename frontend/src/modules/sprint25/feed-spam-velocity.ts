export interface FeedSpamVelocityInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface FeedSpamVelocityResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'posts_min';
}

/**
 * Flags abnormal spam bursts per club channel window.
 */
export function evaluateFeedSpamVelocity(input: FeedSpamVelocityInput): FeedSpamVelocityResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite feed_spam_velocity_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 0 && effectiveValue <= 8;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((8 - effectiveValue).toFixed(2)),
    unit: 'posts_min',
  };
}
