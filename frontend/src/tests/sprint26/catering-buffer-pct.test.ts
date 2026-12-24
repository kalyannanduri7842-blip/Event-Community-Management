import { checkCateringBufferPct } from '../../modules/sprint26/catering-buffer-pct';

describe('checkCateringBufferPct', () => {
  it('passes valid catering_buffer_pct_val readings within [5, 20] pct_buf', () => {
    const res = checkCateringBufferPct({ targetId: 'events-26-a', reading: 12.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 20 and validates bounds', () => {
    expect(checkCateringBufferPct({ targetId: 'events-26-b', reading: 24.0 }).passed).toBe(false);
    expect(() => checkCateringBufferPct({ targetId: '', reading: 12.5 })).toThrow('targetId');
    expect(() => checkCateringBufferPct({ targetId: 'events-26-c', reading: -2 })).toThrow('catering_buffer_pct_val');
  });
});
