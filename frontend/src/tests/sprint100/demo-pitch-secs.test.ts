import { verifyDemoPitchSecs } from '../../modules/sprint100/demo-pitch-secs';

describe('verifyDemoPitchSecs', () => {
  it('passes valid demo_pitch_secs_val inside [60, 240] seconds', () => {
    const res = verifyDemoPitchSecs({ subjectId: 'hackathon-100-a', measured: 150.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 240 and invalid inputs', () => {
    expect(verifyDemoPitchSecs({ subjectId: 'hackathon-100-b', measured: 285.0 }).passed).toBe(false);
    expect(() => verifyDemoPitchSecs({ subjectId: '', measured: 150.0 })).toThrow('subjectId');
    expect(() => verifyDemoPitchSecs({ subjectId: 'hackathon-100-c', measured: -3 })).toThrow('demo_pitch_secs_val');
  });
});
