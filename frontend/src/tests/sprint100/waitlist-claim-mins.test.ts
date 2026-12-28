import { verifyWaitlistClaimMins } from '../../modules/sprint100/waitlist-claim-mins';

describe('verifyWaitlistClaimMins', () => {
  it('passes valid waitlist_claim_mins_val inside [15, 120] minutes', () => {
    const res = verifyWaitlistClaimMins({ subjectId: 'ticketing-100-a', measured: 67.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 120 and invalid inputs', () => {
    expect(verifyWaitlistClaimMins({ subjectId: 'ticketing-100-b', measured: 146.25 }).passed).toBe(false);
    expect(() => verifyWaitlistClaimMins({ subjectId: '', measured: 67.5 })).toThrow('subjectId');
    expect(() => verifyWaitlistClaimMins({ subjectId: 'ticketing-100-c', measured: -3 })).toThrow('waitlist_claim_mins_val');
  });
});
