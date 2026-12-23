import { evaluateReminderBatchRate } from '../../modules/sprint25/reminder-batch-rate';

describe('evaluateReminderBatchRate', () => {
  it('approves nominal reminder_batch_rate_score values inside [10, 500] msgs_sec', () => {
    const ok = evaluateReminderBatchRate({ entityKey: 'notifications-101', observedMetric: 255.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 500 and rejects negative inputs', () => {
    const over = evaluateReminderBatchRate({ entityKey: 'notifications-102', observedMetric: 622.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateReminderBatchRate({ entityKey: '', observedMetric: 255.0 })).toThrow('entityKey');
    expect(() => evaluateReminderBatchRate({ entityKey: 'notifications-103', observedMetric: -1 })).toThrow('reminder_batch_rate_score');
  });
});
