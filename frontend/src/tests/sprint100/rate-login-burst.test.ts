import { verifyRateLoginBurst } from '../../modules/sprint100/rate-login-burst';

describe('verifyRateLoginBurst', () => {
  it('passes valid rate_login_burst_val inside [1, 5] tries_min', () => {
    const res = verifyRateLoginBurst({ subjectId: 'security-100-a', measured: 3.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 5 and invalid inputs', () => {
    expect(verifyRateLoginBurst({ subjectId: 'security-100-b', measured: 9.0 }).passed).toBe(false);
    expect(() => verifyRateLoginBurst({ subjectId: '', measured: 3.0 })).toThrow('subjectId');
    expect(() => verifyRateLoginBurst({ subjectId: 'security-100-c', measured: -3 })).toThrow('rate_login_burst_val');
  });
});
