import { verifyBulkDeptDiscount } from '../../modules/sprint100/bulk-dept-discount';

describe('verifyBulkDeptDiscount', () => {
  it('passes valid bulk_dept_discount_val inside [0, 35] pct_disc', () => {
    const res = verifyBulkDeptDiscount({ subjectId: 'ticketing-100-a', measured: 17.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 35 and invalid inputs', () => {
    expect(verifyBulkDeptDiscount({ subjectId: 'ticketing-100-b', measured: 43.75 }).passed).toBe(false);
    expect(() => verifyBulkDeptDiscount({ subjectId: '', measured: 17.5 })).toThrow('subjectId');
    expect(() => verifyBulkDeptDiscount({ subjectId: 'ticketing-100-c', measured: -3 })).toThrow('bulk_dept_discount_val');
  });
});
