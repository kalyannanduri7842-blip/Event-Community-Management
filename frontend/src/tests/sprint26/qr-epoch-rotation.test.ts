import { checkQrEpochRotation } from '../../modules/sprint26/qr-epoch-rotation';

describe('checkQrEpochRotation', () => {
  it('passes valid qr_epoch_rotation_val readings within [24, 168] hours', () => {
    const res = checkQrEpochRotation({ targetId: 'security-26-a', reading: 96.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 168 and validates bounds', () => {
    expect(checkQrEpochRotation({ targetId: 'security-26-b', reading: 204.0 }).passed).toBe(false);
    expect(() => checkQrEpochRotation({ targetId: '', reading: 96.0 })).toThrow('targetId');
    expect(() => checkQrEpochRotation({ targetId: 'security-26-c', reading: -2 })).toThrow('qr_epoch_rotation_val');
  });
});
