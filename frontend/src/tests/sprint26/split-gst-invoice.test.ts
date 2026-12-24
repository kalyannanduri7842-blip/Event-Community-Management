import { checkSplitGstInvoice } from '../../modules/sprint26/split-gst-invoice';

describe('checkSplitGstInvoice', () => {
  it('passes valid split_gst_invoice_val readings within [0, 18] pct_gst', () => {
    const res = checkSplitGstInvoice({ targetId: 'payments-26-a', reading: 9.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 18 and validates bounds', () => {
    expect(checkSplitGstInvoice({ targetId: 'payments-26-b', reading: 22.5 }).passed).toBe(false);
    expect(() => checkSplitGstInvoice({ targetId: '', reading: 9.0 })).toThrow('targetId');
    expect(() => checkSplitGstInvoice({ targetId: 'payments-26-c', reading: -2 })).toThrow('split_gst_invoice_val');
  });
});
