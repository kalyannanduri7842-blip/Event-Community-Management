import { verifyHikariWaitMs } from '../../modules/sprint100/hikari-wait-ms';

describe('verifyHikariWaitMs', () => {
  it('passes valid hikari_wait_ms_val inside [1, 100] ms', () => {
    const res = verifyHikariWaitMs({ subjectId: 'db-100-a', measured: 50.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyHikariWaitMs({ subjectId: 'db-100-b', measured: 124.75 }).passed).toBe(false);
    expect(() => verifyHikariWaitMs({ subjectId: '', measured: 50.5 })).toThrow('subjectId');
    expect(() => verifyHikariWaitMs({ subjectId: 'db-100-c', measured: -3 })).toThrow('hikari_wait_ms_val');
  });
});
