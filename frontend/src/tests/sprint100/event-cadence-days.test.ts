import { verifyEventCadenceDays } from '../../modules/sprint100/event-cadence-days';

describe('verifyEventCadenceDays', () => {
  it('passes valid event_cadence_days_val inside [1, 60] days_gap', () => {
    const res = verifyEventCadenceDays({ subjectId: 'community-100-a', measured: 30.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 60 and invalid inputs', () => {
    expect(verifyEventCadenceDays({ subjectId: 'community-100-b', measured: 74.75 }).passed).toBe(false);
    expect(() => verifyEventCadenceDays({ subjectId: '', measured: 30.5 })).toThrow('subjectId');
    expect(() => verifyEventCadenceDays({ subjectId: 'community-100-c', measured: -3 })).toThrow('event_cadence_days_val');
  });
});
