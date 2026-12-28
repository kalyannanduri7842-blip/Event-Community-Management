import { verifyBudgetContingency } from '../../modules/sprint100/budget-contingency';

describe('verifyBudgetContingency', () => {
  it('passes valid budget_contingency_val inside [10, 30] pct_res', () => {
    const res = verifyBudgetContingency({ subjectId: 'organizer-100-a', measured: 20.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 30 and invalid inputs', () => {
    expect(verifyBudgetContingency({ subjectId: 'organizer-100-b', measured: 35.0 }).passed).toBe(false);
    expect(() => verifyBudgetContingency({ subjectId: '', measured: 20.0 })).toThrow('subjectId');
    expect(() => verifyBudgetContingency({ subjectId: 'organizer-100-c', measured: -3 })).toThrow('budget_contingency_val');
  });
});
