import { verifySettlementTPlus } from '../../modules/sprint100/settlement-t-plus';

describe('verifySettlementTPlus', () => {
  it('passes valid settlement_t_plus_val inside [1, 3] days', () => {
    const res = verifySettlementTPlus({ subjectId: 'payments-100-a', measured: 2.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 3 and invalid inputs', () => {
    expect(verifySettlementTPlus({ subjectId: 'payments-100-b', measured: 7.0 }).passed).toBe(false);
    expect(() => verifySettlementTPlus({ subjectId: '', measured: 2.0 })).toThrow('subjectId');
    expect(() => verifySettlementTPlus({ subjectId: 'payments-100-c', measured: -3 })).toThrow('settlement_t_plus_val');
  });
});
