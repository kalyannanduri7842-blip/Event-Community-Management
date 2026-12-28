import { verifyTeamLeadRatio } from '../../modules/sprint100/team-lead-ratio';

describe('verifyTeamLeadRatio', () => {
  it('passes valid team_lead_ratio_val inside [1, 10] volunteers', () => {
    const res = verifyTeamLeadRatio({ subjectId: 'volunteers-100-a', measured: 5.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 10 and invalid inputs', () => {
    expect(verifyTeamLeadRatio({ subjectId: 'volunteers-100-b', measured: 14.0 }).passed).toBe(false);
    expect(() => verifyTeamLeadRatio({ subjectId: '', measured: 5.5 })).toThrow('subjectId');
    expect(() => verifyTeamLeadRatio({ subjectId: 'volunteers-100-c', measured: -3 })).toThrow('team_lead_ratio_val');
  });
});
