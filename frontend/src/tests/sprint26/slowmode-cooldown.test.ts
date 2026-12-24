import { checkSlowmodeCooldown } from '../../modules/sprint26/slowmode-cooldown';

describe('checkSlowmodeCooldown', () => {
  it('passes valid slowmode_cooldown_val readings within [3, 60] seconds', () => {
    const res = checkSlowmodeCooldown({ targetId: 'messaging-26-a', reading: 31.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 60 and validates bounds', () => {
    expect(checkSlowmodeCooldown({ targetId: 'messaging-26-b', reading: 74.25 }).passed).toBe(false);
    expect(() => checkSlowmodeCooldown({ targetId: '', reading: 31.5 })).toThrow('targetId');
    expect(() => checkSlowmodeCooldown({ targetId: 'messaging-26-c', reading: -2 })).toThrow('slowmode_cooldown_val');
  });
});
