import { checkVipCompDilution } from '../../modules/sprint26/vip-comp-dilution';

describe('checkVipCompDilution', () => {
  it('passes valid vip_comp_dilution_val readings within [0, 12] pct_comp', () => {
    const res = checkVipCompDilution({ targetId: 'ticketing-26-a', reading: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 12 and validates bounds', () => {
    expect(checkVipCompDilution({ targetId: 'ticketing-26-b', reading: 16.0 }).passed).toBe(false);
    expect(() => checkVipCompDilution({ targetId: '', reading: 6.0 })).toThrow('targetId');
    expect(() => checkVipCompDilution({ targetId: 'ticketing-26-c', reading: -2 })).toThrow('vip_comp_dilution_val');
  });
});
