import { verifyCancelFeeSlab } from '../../modules/sprint100/cancel-fee-slab';

describe('verifyCancelFeeSlab', () => {
  it('passes valid cancel_fee_slab_val inside [0, 15] pct_fee', () => {
    const res = verifyCancelFeeSlab({ subjectId: 'ticketing-100-a', measured: 7.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 15 and invalid inputs', () => {
    expect(verifyCancelFeeSlab({ subjectId: 'ticketing-100-b', measured: 19.0 }).passed).toBe(false);
    expect(() => verifyCancelFeeSlab({ subjectId: '', measured: 7.5 })).toThrow('subjectId');
    expect(() => verifyCancelFeeSlab({ subjectId: 'ticketing-100-c', measured: -3 })).toThrow('cancel_fee_slab_val');
  });
});
