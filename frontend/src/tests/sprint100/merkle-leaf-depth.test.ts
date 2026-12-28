import { verifyMerkleLeafDepth } from '../../modules/sprint100/merkle-leaf-depth';

describe('verifyMerkleLeafDepth', () => {
  it('passes valid merkle_leaf_depth_val inside [1, 20] depth', () => {
    const res = verifyMerkleLeafDepth({ subjectId: 'certificates-100-a', measured: 10.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 20 and invalid inputs', () => {
    expect(verifyMerkleLeafDepth({ subjectId: 'certificates-100-b', measured: 24.75 }).passed).toBe(false);
    expect(() => verifyMerkleLeafDepth({ subjectId: '', measured: 10.5 })).toThrow('subjectId');
    expect(() => verifyMerkleLeafDepth({ subjectId: 'certificates-100-c', measured: -3 })).toThrow('merkle_leaf_depth_val');
  });
});
