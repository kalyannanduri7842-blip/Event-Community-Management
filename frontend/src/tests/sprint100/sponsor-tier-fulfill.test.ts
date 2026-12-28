import { verifySponsorTierFulfill } from '../../modules/sprint100/sponsor-tier-fulfill';

describe('verifySponsorTierFulfill', () => {
  it('passes valid sponsor_tier_fulfill_val inside [95, 100] pct_done', () => {
    const res = verifySponsorTierFulfill({ subjectId: 'organizer-100-a', measured: 97.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifySponsorTierFulfill({ subjectId: 'organizer-100-b', measured: 104.0 }).passed).toBe(false);
    expect(() => verifySponsorTierFulfill({ subjectId: '', measured: 97.5 })).toThrow('subjectId');
    expect(() => verifySponsorTierFulfill({ subjectId: 'organizer-100-c', measured: -3 })).toThrow('sponsor_tier_fulfill_val');
  });
});
