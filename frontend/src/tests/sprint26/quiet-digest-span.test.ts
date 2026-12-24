import { checkQuietDigestSpan } from '../../modules/sprint26/quiet-digest-span';

describe('checkQuietDigestSpan', () => {
  it('passes valid quiet_digest_span_val readings within [6, 10] hours', () => {
    const res = checkQuietDigestSpan({ targetId: 'notifications-26-a', reading: 8.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 10 and validates bounds', () => {
    expect(checkQuietDigestSpan({ targetId: 'notifications-26-b', reading: 14.0 }).passed).toBe(false);
    expect(() => checkQuietDigestSpan({ targetId: '', reading: 8.0 })).toThrow('targetId');
    expect(() => checkQuietDigestSpan({ targetId: 'notifications-26-c', reading: -2 })).toThrow('quiet_digest_span_val');
  });
});
