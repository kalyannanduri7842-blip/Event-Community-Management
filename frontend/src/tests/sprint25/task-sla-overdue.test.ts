import { evaluateTaskSlaOverdue } from '../../modules/sprint25/task-sla-overdue';

describe('evaluateTaskSlaOverdue', () => {
  it('approves nominal task_sla_overdue_score values inside [0, 30] mins_late', () => {
    const ok = evaluateTaskSlaOverdue({ entityKey: 'volunteers-101', observedMetric: 15.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 30 and rejects negative inputs', () => {
    const over = evaluateTaskSlaOverdue({ entityKey: 'volunteers-102', observedMetric: 37.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateTaskSlaOverdue({ entityKey: '', observedMetric: 15.0 })).toThrow('entityKey');
    expect(() => evaluateTaskSlaOverdue({ entityKey: 'volunteers-103', observedMetric: -1 })).toThrow('task_sla_overdue_score');
  });
});
