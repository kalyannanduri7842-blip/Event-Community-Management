import { checkVerifySlugEntropy } from '../../modules/sprint26/verify-slug-entropy';

describe('checkVerifySlugEntropy', () => {
  it('passes valid verify_slug_entropy_val readings within [16, 64] chars', () => {
    const res = checkVerifySlugEntropy({ targetId: 'certificates-26-a', reading: 40.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 64 and validates bounds', () => {
    expect(checkVerifySlugEntropy({ targetId: 'certificates-26-b', reading: 76.0 }).passed).toBe(false);
    expect(() => checkVerifySlugEntropy({ targetId: '', reading: 40.0 })).toThrow('targetId');
    expect(() => checkVerifySlugEntropy({ targetId: 'certificates-26-c', reading: -2 })).toThrow('verify_slug_entropy_val');
  });
});
