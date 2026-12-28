import { verifyAntiPassbackSec } from '../../modules/sprint100/anti-passback-sec';

describe('verifyAntiPassbackSec', () => {
  it('passes valid anti_passback_sec_val inside [30, 600] seconds', () => {
    const res = verifyAntiPassbackSec({ subjectId: 'attendance-100-a', measured: 315.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 600 and invalid inputs', () => {
    expect(verifyAntiPassbackSec({ subjectId: 'attendance-100-b', measured: 742.5 }).passed).toBe(false);
    expect(() => verifyAntiPassbackSec({ subjectId: '', measured: 315.0 })).toThrow('subjectId');
    expect(() => verifyAntiPassbackSec({ subjectId: 'attendance-100-c', measured: -3 })).toThrow('anti_passback_sec_val');
  });
});
