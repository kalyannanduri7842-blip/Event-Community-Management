import { evaluateTeamSizeBalance } from '../../modules/sprint25/team-size-balance';

describe('evaluateTeamSizeBalance', () => {
  it('approves nominal team_size_balance_score values inside [2, 4] members', () => {
    const ok = evaluateTeamSizeBalance({ entityKey: 'hackathon-101', observedMetric: 3.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 4 and rejects negative inputs', () => {
    const over = evaluateTeamSizeBalance({ entityKey: 'hackathon-102', observedMetric: 9.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateTeamSizeBalance({ entityKey: '', observedMetric: 3.0 })).toThrow('entityKey');
    expect(() => evaluateTeamSizeBalance({ entityKey: 'hackathon-103', observedMetric: -1 })).toThrow('team_size_balance_score');
  });
});
