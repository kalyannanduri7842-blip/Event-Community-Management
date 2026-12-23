import { evaluateGroupPassBundle } from '../../modules/sprint25/group-pass-bundle';

describe('evaluateGroupPassBundle', () => {
  it('approves nominal group_pass_bundle_score values inside [2, 15] delegates', () => {
    const ok = evaluateGroupPassBundle({ entityKey: 'ticketing-101', observedMetric: 8.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 15 and rejects negative inputs', () => {
    const over = evaluateGroupPassBundle({ entityKey: 'ticketing-102', observedMetric: 20.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateGroupPassBundle({ entityKey: '', observedMetric: 8.5 })).toThrow('entityKey');
    expect(() => evaluateGroupPassBundle({ entityKey: 'ticketing-103', observedMetric: -1 })).toThrow('group_pass_bundle_score');
  });
});
