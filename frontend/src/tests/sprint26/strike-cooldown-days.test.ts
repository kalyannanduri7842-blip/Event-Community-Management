import { checkStrikeCooldownDays } from '../../modules/sprint26/strike-cooldown-days';

describe('checkStrikeCooldownDays', () => {
  it('passes valid strike_cooldown_days_val readings within [7, 90] days', () => {
    const res = checkStrikeCooldownDays({ targetId: 'moderation-26-a', reading: 48.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 90 and validates bounds', () => {
    expect(checkStrikeCooldownDays({ targetId: 'moderation-26-b', reading: 110.75 }).passed).toBe(false);
    expect(() => checkStrikeCooldownDays({ targetId: '', reading: 48.5 })).toThrow('targetId');
    expect(() => checkStrikeCooldownDays({ targetId: 'moderation-26-c', reading: -2 })).toThrow('strike_cooldown_days_val');
  });
});
