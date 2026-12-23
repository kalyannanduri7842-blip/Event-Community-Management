import { evaluateCartHoldTimeout } from '../../modules/sprint25/cart-hold-timeout';

describe('evaluateCartHoldTimeout', () => {
  it('approves nominal cart_hold_timeout_score values inside [60, 600] seconds', () => {
    const ok = evaluateCartHoldTimeout({ entityKey: 'ticketing-101', observedMetric: 330.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 600 and rejects negative inputs', () => {
    const over = evaluateCartHoldTimeout({ entityKey: 'ticketing-102', observedMetric: 735.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateCartHoldTimeout({ entityKey: '', observedMetric: 330.0 })).toThrow('entityKey');
    expect(() => evaluateCartHoldTimeout({ entityKey: 'ticketing-103', observedMetric: -1 })).toThrow('cart_hold_timeout_score');
  });
});
