import { verifyFunnelDropAlert } from '../../modules/sprint100/funnel-drop-alert';

describe('verifyFunnelDropAlert', () => {
  it('passes valid funnel_drop_alert_val inside [0, 35] pct_drop', () => {
    const res = verifyFunnelDropAlert({ subjectId: 'analytics-100-a', measured: 17.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 35 and invalid inputs', () => {
    expect(verifyFunnelDropAlert({ subjectId: 'analytics-100-b', measured: 43.75 }).passed).toBe(false);
    expect(() => verifyFunnelDropAlert({ subjectId: '', measured: 17.5 })).toThrow('subjectId');
    expect(() => verifyFunnelDropAlert({ subjectId: 'analytics-100-c', measured: -3 })).toThrow('funnel_drop_alert_val');
  });
});
