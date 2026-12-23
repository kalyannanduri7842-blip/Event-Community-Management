import { evaluateRefundGraceHours } from '../../modules/sprint25/refund-grace-hours';

describe('evaluateRefundGraceHours', () => {
  it('approves nominal refund_grace_hours_score values inside [24, 720] hours_notice', () => {
    const ok = evaluateRefundGraceHours({ entityKey: 'payments-101', observedMetric: 372.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 720 and rejects negative inputs', () => {
    const over = evaluateRefundGraceHours({ entityKey: 'payments-102', observedMetric: 894.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateRefundGraceHours({ entityKey: '', observedMetric: 372.0 })).toThrow('entityKey');
    expect(() => evaluateRefundGraceHours({ entityKey: 'payments-103', observedMetric: -1 })).toThrow('refund_grace_hours_score');
  });
});
