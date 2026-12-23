import { evaluateJudgeRubricSpread } from '../../modules/sprint25/judge-rubric-spread';

describe('evaluateJudgeRubricSpread', () => {
  it('approves nominal judge_rubric_spread_score values inside [0, 100] points', () => {
    const ok = evaluateJudgeRubricSpread({ entityKey: 'hackathon-101', observedMetric: 50.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateJudgeRubricSpread({ entityKey: 'hackathon-102', observedMetric: 125.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateJudgeRubricSpread({ entityKey: '', observedMetric: 50.0 })).toThrow('entityKey');
    expect(() => evaluateJudgeRubricSpread({ entityKey: 'hackathon-103', observedMetric: -1 })).toThrow('judge_rubric_spread_score');
  });
});
