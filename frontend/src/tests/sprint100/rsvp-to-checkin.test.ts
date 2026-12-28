import { verifyRsvpToCheckin } from '../../modules/sprint100/rsvp-to-checkin';

describe('verifyRsvpToCheckin', () => {
  it('passes valid rsvp_to_checkin_val inside [62, 100] pct_show', () => {
    const res = verifyRsvpToCheckin({ subjectId: 'analytics-100-a', measured: 81.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyRsvpToCheckin({ subjectId: 'analytics-100-b', measured: 109.5 }).passed).toBe(false);
    expect(() => verifyRsvpToCheckin({ subjectId: '', measured: 81.0 })).toThrow('subjectId');
    expect(() => verifyRsvpToCheckin({ subjectId: 'analytics-100-c', measured: -3 })).toThrow('rsvp_to_checkin_val');
  });
});
