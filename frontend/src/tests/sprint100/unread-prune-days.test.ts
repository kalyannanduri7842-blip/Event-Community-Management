import { verifyUnreadPruneDays } from '../../modules/sprint100/unread-prune-days';

describe('verifyUnreadPruneDays', () => {
  it('passes valid unread_prune_days_val inside [7, 90] days', () => {
    const res = verifyUnreadPruneDays({ subjectId: 'messaging-100-a', measured: 48.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 90 and invalid inputs', () => {
    expect(verifyUnreadPruneDays({ subjectId: 'messaging-100-b', measured: 110.75 }).passed).toBe(false);
    expect(() => verifyUnreadPruneDays({ subjectId: '', measured: 48.5 })).toThrow('subjectId');
    expect(() => verifyUnreadPruneDays({ subjectId: 'messaging-100-c', measured: -3 })).toThrow('unread_prune_days_val');
  });
});
