import { evaluateQnaQuestionLen } from '../../modules/sprint25/qna-question-len';

describe('evaluateQnaQuestionLen', () => {
  it('approves nominal qna_question_len_score values inside [15, 280] chars', () => {
    const ok = evaluateQnaQuestionLen({ entityKey: 'messaging-101', observedMetric: 147.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 280 and rejects negative inputs', () => {
    const over = evaluateQnaQuestionLen({ entityKey: 'messaging-102', observedMetric: 346.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateQnaQuestionLen({ entityKey: '', observedMetric: 147.5 })).toThrow('entityKey');
    expect(() => evaluateQnaQuestionLen({ entityKey: 'messaging-103', observedMetric: -1 })).toThrow('qna_question_len_score');
  });
});
