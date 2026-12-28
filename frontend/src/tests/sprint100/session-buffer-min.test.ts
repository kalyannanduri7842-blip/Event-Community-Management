import { verifySessionBufferMin } from '../../modules/sprint100/session-buffer-min';

describe('verifySessionBufferMin', () => {
  it('passes valid session_buffer_min_val inside [10, 30] minutes', () => {
    const res = verifySessionBufferMin({ subjectId: 'events-100-a', measured: 20.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 30 and invalid inputs', () => {
    expect(verifySessionBufferMin({ subjectId: 'events-100-b', measured: 35.0 }).passed).toBe(false);
    expect(() => verifySessionBufferMin({ subjectId: '', measured: 20.0 })).toThrow('subjectId');
    expect(() => verifySessionBufferMin({ subjectId: 'events-100-c', measured: -3 })).toThrow('session_buffer_min_val');
  });
});
