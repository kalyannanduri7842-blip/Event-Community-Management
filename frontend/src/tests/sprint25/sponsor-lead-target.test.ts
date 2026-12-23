import { evaluateSponsorLeadTarget } from '../../modules/sprint25/sponsor-lead-target';

describe('evaluateSponsorLeadTarget', () => {
  it('approves nominal sponsor_lead_target_score values inside [20, 500] scans', () => {
    const ok = evaluateSponsorLeadTarget({ entityKey: 'organizer-101', observedMetric: 260.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 500 and rejects negative inputs', () => {
    const over = evaluateSponsorLeadTarget({ entityKey: 'organizer-102', observedMetric: 620.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateSponsorLeadTarget({ entityKey: '', observedMetric: 260.0 })).toThrow('entityKey');
    expect(() => evaluateSponsorLeadTarget({ entityKey: 'organizer-103', observedMetric: -1 })).toThrow('sponsor_lead_target_score');
  });
});
