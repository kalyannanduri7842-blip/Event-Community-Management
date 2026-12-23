import { evaluateEarlybirdTierRatio } from '../../modules/sprint25/earlybird-tier-ratio';

describe('evaluateEarlybirdTierRatio', () => {
  it('approves nominal earlybird_tier_ratio_score values inside [5, 35] pct_quota', () => {
    const ok = evaluateEarlybirdTierRatio({ entityKey: 'ticketing-101', observedMetric: 20.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 35 and rejects negative inputs', () => {
    const over = evaluateEarlybirdTierRatio({ entityKey: 'ticketing-102', observedMetric: 42.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateEarlybirdTierRatio({ entityKey: '', observedMetric: 20.0 })).toThrow('entityKey');
    expect(() => evaluateEarlybirdTierRatio({ entityKey: 'ticketing-103', observedMetric: -1 })).toThrow('earlybird_tier_ratio_score');
  });
});
