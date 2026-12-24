import { checkMealVoucherElig } from '../../modules/sprint26/meal-voucher-elig';

describe('checkMealVoucherElig', () => {
  it('passes valid meal_voucher_elig_val readings within [4, 16] hours', () => {
    const res = checkMealVoucherElig({ targetId: 'volunteers-26-a', reading: 10.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 16 and validates bounds', () => {
    expect(checkMealVoucherElig({ targetId: 'volunteers-26-b', reading: 20.0 }).passed).toBe(false);
    expect(() => checkMealVoucherElig({ targetId: '', reading: 10.0 })).toThrow('targetId');
    expect(() => checkMealVoucherElig({ targetId: 'volunteers-26-c', reading: -2 })).toThrow('meal_voucher_elig_val');
  });
});
