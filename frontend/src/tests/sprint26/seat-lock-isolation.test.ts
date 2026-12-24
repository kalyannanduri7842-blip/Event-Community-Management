import { checkSeatLockIsolation } from '../../modules/sprint26/seat-lock-isolation';

describe('checkSeatLockIsolation', () => {
  it('passes valid seat_lock_isolation_val readings within [5, 1500] ms', () => {
    const res = checkSeatLockIsolation({ targetId: 'db-26-a', reading: 752.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 1500 and validates bounds', () => {
    expect(checkSeatLockIsolation({ targetId: 'db-26-b', reading: 1873.75 }).passed).toBe(false);
    expect(() => checkSeatLockIsolation({ targetId: '', reading: 752.5 })).toThrow('targetId');
    expect(() => checkSeatLockIsolation({ targetId: 'db-26-c', reading: -2 })).toThrow('seat_lock_isolation_val');
  });
});
