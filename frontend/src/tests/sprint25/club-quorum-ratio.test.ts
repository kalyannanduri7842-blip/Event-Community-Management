import { evaluateClubQuorumRatio } from '../../modules/sprint25/club-quorum-ratio';

describe('evaluateClubQuorumRatio', () => {
  it('approves nominal club_quorum_ratio_score values inside [50, 100] pct', () => {
    const ok = evaluateClubQuorumRatio({ entityKey: 'community-101', observedMetric: 75.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateClubQuorumRatio({ entityKey: 'community-102', observedMetric: 112.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateClubQuorumRatio({ entityKey: '', observedMetric: 75.0 })).toThrow('entityKey');
    expect(() => evaluateClubQuorumRatio({ entityKey: 'community-103', observedMetric: -1 })).toThrow('club_quorum_ratio_score');
  });
});
