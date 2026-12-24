import { checkWristbandReentry } from '../../modules/sprint26/wristband-reentry';

describe('checkWristbandReentry', () => {
  it('passes valid wristband_reentry_val readings within [1, 6] scans_day', () => {
    const res = checkWristbandReentry({ targetId: 'attendance-26-a', reading: 3.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 6 and validates bounds', () => {
    expect(checkWristbandReentry({ targetId: 'attendance-26-b', reading: 10.0 }).passed).toBe(false);
    expect(() => checkWristbandReentry({ targetId: '', reading: 3.5 })).toThrow('targetId');
    expect(() => checkWristbandReentry({ targetId: 'attendance-26-c', reading: -2 })).toThrow('wristband_reentry_val');
  });
});
