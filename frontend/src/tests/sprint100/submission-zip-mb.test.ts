import { verifySubmissionZipMb } from '../../modules/sprint100/submission-zip-mb';

describe('verifySubmissionZipMb', () => {
  it('passes valid submission_zip_mb_val inside [1, 100] MB', () => {
    const res = verifySubmissionZipMb({ subjectId: 'hackathon-100-a', measured: 50.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifySubmissionZipMb({ subjectId: 'hackathon-100-b', measured: 124.75 }).passed).toBe(false);
    expect(() => verifySubmissionZipMb({ subjectId: '', measured: 50.5 })).toThrow('subjectId');
    expect(() => verifySubmissionZipMb({ subjectId: 'hackathon-100-c', measured: -3 })).toThrow('submission_zip_mb_val');
  });
});
