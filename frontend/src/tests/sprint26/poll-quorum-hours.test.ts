import { checkPollQuorumHours } from '../../modules/sprint26/poll-quorum-hours';

describe('checkPollQuorumHours', () => {
  it('passes valid poll_quorum_hours_val readings within [24, 168] hours', () => {
    const res = checkPollQuorumHours({ targetId: 'community-26-a', reading: 96.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 168 and validates bounds', () => {
    expect(checkPollQuorumHours({ targetId: 'community-26-b', reading: 204.0 }).passed).toBe(false);
    expect(() => checkPollQuorumHours({ targetId: '', reading: 96.0 })).toThrow('targetId');
    expect(() => checkPollQuorumHours({ targetId: 'community-26-c', reading: -2 })).toThrow('poll_quorum_hours_val');
  });
});
