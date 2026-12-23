export interface VenueOccupancyCapInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface VenueOccupancyCapResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'seats';
}

/**
 * Enforces strict auditorium seating and standing room safety bounds.
 */
export function evaluateVenueOccupancyCap(input: VenueOccupancyCapInput): VenueOccupancyCapResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite venue_occupancy_cap_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 10 && effectiveValue <= 850;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((850 - effectiveValue).toFixed(2)),
    unit: 'seats',
  };
}
