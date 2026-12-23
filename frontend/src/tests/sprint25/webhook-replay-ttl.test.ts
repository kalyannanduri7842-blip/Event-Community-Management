import { evaluateWebhookReplayTtl } from '../../modules/sprint25/webhook-replay-ttl';

describe('evaluateWebhookReplayTtl', () => {
  it('approves nominal webhook_replay_ttl_score values inside [0, 300] seconds', () => {
    const ok = evaluateWebhookReplayTtl({ entityKey: 'security-101', observedMetric: 150.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 300 and rejects negative inputs', () => {
    const over = evaluateWebhookReplayTtl({ entityKey: 'security-102', observedMetric: 375.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateWebhookReplayTtl({ entityKey: '', observedMetric: 150.0 })).toThrow('entityKey');
    expect(() => evaluateWebhookReplayTtl({ entityKey: 'security-103', observedMetric: -1 })).toThrow('webhook_replay_ttl_score');
  });
});
