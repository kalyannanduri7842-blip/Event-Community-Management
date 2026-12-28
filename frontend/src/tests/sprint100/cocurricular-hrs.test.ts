import { verifyCocurricularHrs } from '../../modules/sprint100/cocurricular-hrs';

describe('verifyCocurricularHrs', () => {
  it('passes valid cocurricular_hrs_val inside [1, 120] hours', () => {
    const res = verifyCocurricularHrs({ subjectId: 'student-100-a', measured: 60.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 120 and invalid inputs', () => {
    expect(verifyCocurricularHrs({ subjectId: 'student-100-b', measured: 149.75 }).passed).toBe(false);
    expect(() => verifyCocurricularHrs({ subjectId: '', measured: 60.5 })).toThrow('subjectId');
    expect(() => verifyCocurricularHrs({ subjectId: 'student-100-c', measured: -3 })).toThrow('cocurricular_hrs_val');
  });
});
