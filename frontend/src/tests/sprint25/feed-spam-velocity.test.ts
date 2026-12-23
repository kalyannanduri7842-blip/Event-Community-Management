import { evaluateFeedSpamVelocity } from '../../modules/sprint25/feed-spam-velocity';

describe('evaluateFeedSpamVelocity', () => {
  it('approves nominal feed_spam_velocity_score values inside [0, 8] posts_min', () => {
    const ok = evaluateFeedSpamVelocity({ entityKey: 'community-101', observedMetric: 4.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 8 and rejects negative inputs', () => {
    const over = evaluateFeedSpamVelocity({ entityKey: 'community-102', observedMetric: 13.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateFeedSpamVelocity({ entityKey: '', observedMetric: 4.0 })).toThrow('entityKey');
    expect(() => evaluateFeedSpamVelocity({ entityKey: 'community-103', observedMetric: -1 })).toThrow('feed_spam_velocity_score');
  });
});
