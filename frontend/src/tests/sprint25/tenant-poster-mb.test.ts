import { evaluateTenantPosterMb } from '../../modules/sprint25/tenant-poster-mb';

describe('evaluateTenantPosterMb', () => {
  it('approves nominal tenant_poster_mb_score values inside [1, 5] MB', () => {
    const ok = evaluateTenantPosterMb({ entityKey: 'admin-101', observedMetric: 3.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 5 and rejects negative inputs', () => {
    const over = evaluateTenantPosterMb({ entityKey: 'admin-102', observedMetric: 10.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateTenantPosterMb({ entityKey: '', observedMetric: 3.0 })).toThrow('entityKey');
    expect(() => evaluateTenantPosterMb({ entityKey: 'admin-103', observedMetric: -1 })).toThrow('tenant_poster_mb_score');
  });
});
