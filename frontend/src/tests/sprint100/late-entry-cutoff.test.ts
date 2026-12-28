import { verifyLateEntryCutoff } from '../../modules/sprint100/late-entry-cutoff';

describe('verifyLateEntryCutoff', () => {
  it('passes valid late_entry_cutoff_val inside [5, 30] minutes', () => {
    const res = verifyLateEntryCutoff({ subjectId: 'attendance-100-a', measured: 17.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 30 and invalid inputs', () => {
    expect(verifyLateEntryCutoff({ subjectId: 'attendance-100-b', measured: 36.25 }).passed).toBe(false);
    expect(() => verifyLateEntryCutoff({ subjectId: '', measured: 17.5 })).toThrow('subjectId');
    expect(() => verifyLateEntryCutoff({ subjectId: 'attendance-100-c', measured: -3 })).toThrow('late_entry_cutoff_val');
  });
});
