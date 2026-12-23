import { evaluateApprovalLeadDays } from '../../modules/sprint25/approval-lead-days';

describe('evaluateApprovalLeadDays', () => {
  it('approves nominal approval_lead_days_score values inside [3, 180] days', () => {
    const ok = evaluateApprovalLeadDays({ entityKey: 'events-101', observedMetric: 91.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 180 and rejects negative inputs', () => {
    const over = evaluateApprovalLeadDays({ entityKey: 'events-102', observedMetric: 224.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateApprovalLeadDays({ entityKey: '', observedMetric: 91.5 })).toThrow('entityKey');
    expect(() => evaluateApprovalLeadDays({ entityKey: 'events-103', observedMetric: -1 })).toThrow('approval_lead_days_score');
  });
});
