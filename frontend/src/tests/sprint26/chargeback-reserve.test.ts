import { checkChargebackReserve } from '../../modules/sprint26/chargeback-reserve';

describe('checkChargebackReserve', () => {
  it('passes valid chargeback_reserve_val readings within [2, 10] pct_hold', () => {
    const res = checkChargebackReserve({ targetId: 'payments-26-a', reading: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 10 and validates bounds', () => {
    expect(checkChargebackReserve({ targetId: 'payments-26-b', reading: 14.0 }).passed).toBe(false);
    expect(() => checkChargebackReserve({ targetId: '', reading: 6.0 })).toThrow('targetId');
    expect(() => checkChargebackReserve({ targetId: 'payments-26-c', reading: -2 })).toThrow('chargeback_reserve_val');
  });
});
