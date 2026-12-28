import { verifyPowerKvaHeadroom } from '../../modules/sprint100/power-kva-headroom';

describe('verifyPowerKvaHeadroom', () => {
  it('passes valid power_kva_headroom_val inside [10, 80] pct_kva', () => {
    const res = verifyPowerKvaHeadroom({ subjectId: 'events-100-a', measured: 45.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 80 and invalid inputs', () => {
    expect(verifyPowerKvaHeadroom({ subjectId: 'events-100-b', measured: 97.5 }).passed).toBe(false);
    expect(() => verifyPowerKvaHeadroom({ subjectId: '', measured: 45.0 })).toThrow('subjectId');
    expect(() => verifyPowerKvaHeadroom({ subjectId: 'events-100-c', measured: -3 })).toThrow('power_kva_headroom_val');
  });
});
