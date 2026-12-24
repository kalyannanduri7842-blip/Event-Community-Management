import { checkOfflineSqliteSync } from '../../modules/sprint26/offline-sqlite-sync';

describe('checkOfflineSqliteSync', () => {
  it('passes valid offline_sqlite_sync_val readings within [1, 60] sec_sync', () => {
    const res = checkOfflineSqliteSync({ targetId: 'attendance-26-a', reading: 30.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 60 and validates bounds', () => {
    expect(checkOfflineSqliteSync({ targetId: 'attendance-26-b', reading: 74.75 }).passed).toBe(false);
    expect(() => checkOfflineSqliteSync({ targetId: '', reading: 30.5 })).toThrow('targetId');
    expect(() => checkOfflineSqliteSync({ targetId: 'attendance-26-c', reading: -2 })).toThrow('offline_sqlite_sync_val');
  });
});
