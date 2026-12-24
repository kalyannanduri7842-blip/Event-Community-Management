import { checkStageNoiseCurfew } from '../../modules/sprint26/stage-noise-curfew';

describe('checkStageNoiseCurfew', () => {
  it('passes valid stage_noise_curfew_val readings within [35, 75] dBA', () => {
    const res = checkStageNoiseCurfew({ targetId: 'events-26-a', reading: 55.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 75 and validates bounds', () => {
    expect(checkStageNoiseCurfew({ targetId: 'events-26-b', reading: 85.0 }).passed).toBe(false);
    expect(() => checkStageNoiseCurfew({ targetId: '', reading: 55.0 })).toThrow('targetId');
    expect(() => checkStageNoiseCurfew({ targetId: 'events-26-c', reading: -2 })).toThrow('stage_noise_curfew_val');
  });
});
