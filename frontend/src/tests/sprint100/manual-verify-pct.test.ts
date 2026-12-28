import { verifyManualVerifyPct } from '../../modules/sprint100/manual-verify-pct';

describe('verifyManualVerifyPct', () => {
  it('passes valid manual_verify_pct_val inside [0, 5] pct_manual', () => {
    const res = verifyManualVerifyPct({ subjectId: 'attendance-100-a', measured: 2.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 5 and invalid inputs', () => {
    expect(verifyManualVerifyPct({ subjectId: 'attendance-100-b', measured: 9.0 }).passed).toBe(false);
    expect(() => verifyManualVerifyPct({ subjectId: '', measured: 2.5 })).toThrow('subjectId');
    expect(() => verifyManualVerifyPct({ subjectId: 'attendance-100-c', measured: -3 })).toThrow('manual_verify_pct_val');
  });
});
