import { checkJudgeConflictGap } from '../../modules/sprint26/judge-conflict-gap';

describe('checkJudgeConflictGap', () => {
  it('passes valid judge_conflict_gap_val readings within [0, 0] conflicts', () => {
    const res = checkJudgeConflictGap({ targetId: 'hackathon-26-a', reading: 0.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 0 and validates bounds', () => {
    expect(checkJudgeConflictGap({ targetId: 'hackathon-26-b', reading: 4.0 }).passed).toBe(false);
    expect(() => checkJudgeConflictGap({ targetId: '', reading: 0.0 })).toThrow('targetId');
    expect(() => checkJudgeConflictGap({ targetId: 'hackathon-26-c', reading: -2 })).toThrow('judge_conflict_gap_val');
  });
});
