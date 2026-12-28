import { verifyPosterMagicVerify } from '../../modules/sprint100/poster-magic-verify';

describe('verifyPosterMagicVerify', () => {
  it('passes valid poster_magic_verify_val inside [0, 0] spoofs', () => {
    const res = verifyPosterMagicVerify({ subjectId: 'security-100-a', measured: 0.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 0 and invalid inputs', () => {
    expect(verifyPosterMagicVerify({ subjectId: 'security-100-b', measured: 4.0 }).passed).toBe(false);
    expect(() => verifyPosterMagicVerify({ subjectId: '', measured: 0.0 })).toThrow('subjectId');
    expect(() => verifyPosterMagicVerify({ subjectId: 'security-100-c', measured: -3 })).toThrow('poster_magic_verify_val');
  });
});
