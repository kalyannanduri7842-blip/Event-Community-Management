import { evaluatePlatformFeeSlab } from '../../modules/sprint25/platform-fee-slab';

describe('evaluatePlatformFeeSlab', () => {
  it('approves nominal platform_fee_slab_score values inside [1, 10] pct', () => {
    const ok = evaluatePlatformFeeSlab({ entityKey: 'payments-101', observedMetric: 5.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 10 and rejects negative inputs', () => {
    const over = evaluatePlatformFeeSlab({ entityKey: 'payments-102', observedMetric: 15.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluatePlatformFeeSlab({ entityKey: '', observedMetric: 5.5 })).toThrow('entityKey');
    expect(() => evaluatePlatformFeeSlab({ entityKey: 'payments-103', observedMetric: -1 })).toThrow('platform_fee_slab_score');
  });
});
