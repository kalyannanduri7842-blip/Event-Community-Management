import { checkNpsWeightedCsat } from '../../modules/sprint26/nps-weighted-csat';

describe('checkNpsWeightedCsat', () => {
  it('passes valid nps_weighted_csat_val readings within [40, 100] nps_score', () => {
    const res = checkNpsWeightedCsat({ targetId: 'analytics-26-a', reading: 70.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkNpsWeightedCsat({ targetId: 'analytics-26-b', reading: 115.0 }).passed).toBe(false);
    expect(() => checkNpsWeightedCsat({ targetId: '', reading: 70.0 })).toThrow('targetId');
    expect(() => checkNpsWeightedCsat({ targetId: 'analytics-26-c', reading: -2 })).toThrow('nps_weighted_csat_val');
  });
});
