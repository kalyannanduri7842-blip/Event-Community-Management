import { checkBuddyPairRatio } from '../../modules/sprint26/buddy-pair-ratio';

describe('checkBuddyPairRatio', () => {
  it('passes valid buddy_pair_ratio_val readings within [10, 100] pct_ratio', () => {
    const res = checkBuddyPairRatio({ targetId: 'volunteers-26-a', reading: 55.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkBuddyPairRatio({ targetId: 'volunteers-26-b', reading: 122.5 }).passed).toBe(false);
    expect(() => checkBuddyPairRatio({ targetId: '', reading: 55.0 })).toThrow('targetId');
    expect(() => checkBuddyPairRatio({ targetId: 'volunteers-26-c', reading: -2 })).toThrow('buddy_pair_ratio_val');
  });
});
