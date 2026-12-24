import { checkArchiveRetention } from '../../modules/sprint26/archive-retention';

describe('checkArchiveRetention', () => {
  it('passes valid archive_retention_val readings within [365, 2555] days', () => {
    const res = checkArchiveRetention({ targetId: 'admin-26-a', reading: 1460.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 2555 and validates bounds', () => {
    expect(checkArchiveRetention({ targetId: 'admin-26-b', reading: 3102.5 }).passed).toBe(false);
    expect(() => checkArchiveRetention({ targetId: '', reading: 1460.0 })).toThrow('targetId');
    expect(() => checkArchiveRetention({ targetId: 'admin-26-c', reading: -2 })).toThrow('archive_retention_val');
  });
});
