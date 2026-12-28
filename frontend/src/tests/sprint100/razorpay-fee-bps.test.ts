import { verifyRazorpayFeeBps } from '../../modules/sprint100/razorpay-fee-bps';

describe('verifyRazorpayFeeBps', () => {
  it('passes valid razorpay_fee_bps_val inside [10, 250] bps', () => {
    const res = verifyRazorpayFeeBps({ subjectId: 'payments-100-a', measured: 130.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 250 and invalid inputs', () => {
    expect(verifyRazorpayFeeBps({ subjectId: 'payments-100-b', measured: 310.0 }).passed).toBe(false);
    expect(() => verifyRazorpayFeeBps({ subjectId: '', measured: 130.0 })).toThrow('subjectId');
    expect(() => verifyRazorpayFeeBps({ subjectId: 'payments-100-c', measured: -3 })).toThrow('razorpay_fee_bps_val');
  });
});
