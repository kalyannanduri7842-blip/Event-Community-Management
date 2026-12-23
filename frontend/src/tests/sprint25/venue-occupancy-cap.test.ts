import { evaluateVenueOccupancyCap } from '../../modules/sprint25/venue-occupancy-cap';

describe('evaluateVenueOccupancyCap', () => {
  it('approves nominal venue_occupancy_cap_score values inside [10, 850] seats', () => {
    const ok = evaluateVenueOccupancyCap({ entityKey: 'events-101', observedMetric: 430.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 850 and rejects negative inputs', () => {
    const over = evaluateVenueOccupancyCap({ entityKey: 'events-102', observedMetric: 1060.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateVenueOccupancyCap({ entityKey: '', observedMetric: 430.0 })).toThrow('entityKey');
    expect(() => evaluateVenueOccupancyCap({ entityKey: 'events-103', observedMetric: -1 })).toThrow('venue_occupancy_cap_score');
  });
});
