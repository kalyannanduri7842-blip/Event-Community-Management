import { evaluateShowupConversion } from '../../modules/sprint25/showup-conversion';

describe('evaluateShowupConversion', () => {
  it('approves nominal showup_conversion_score values inside [60, 100] pct', () => {
    const ok = evaluateShowupConversion({ entityKey: 'analytics-101', observedMetric: 80.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateShowupConversion({ entityKey: 'analytics-102', observedMetric: 110.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateShowupConversion({ entityKey: '', observedMetric: 80.0 })).toThrow('entityKey');
    expect(() => evaluateShowupConversion({ entityKey: 'analytics-103', observedMetric: -1 })).toThrow('showup_conversion_score');
  });
});
