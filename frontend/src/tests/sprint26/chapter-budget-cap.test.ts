import { checkChapterBudgetCap } from '../../modules/sprint26/chapter-budget-cap';

describe('checkChapterBudgetCap', () => {
  it('passes valid chapter_budget_cap_val readings within [100, 50000] inr', () => {
    const res = checkChapterBudgetCap({ targetId: 'community-26-a', reading: 25050.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 50000 and validates bounds', () => {
    expect(checkChapterBudgetCap({ targetId: 'community-26-b', reading: 62475.0 }).passed).toBe(false);
    expect(() => checkChapterBudgetCap({ targetId: '', reading: 25050.0 })).toThrow('targetId');
    expect(() => checkChapterBudgetCap({ targetId: 'community-26-c', reading: -2 })).toThrow('chapter_budget_cap_val');
  });
});
