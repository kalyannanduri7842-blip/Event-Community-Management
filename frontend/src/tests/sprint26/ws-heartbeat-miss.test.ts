import { checkWsHeartbeatMiss } from '../../modules/sprint26/ws-heartbeat-miss';

describe('checkWsHeartbeatMiss', () => {
  it('passes valid ws_heartbeat_miss_val readings within [15, 90] seconds', () => {
    const res = checkWsHeartbeatMiss({ targetId: 'devops-26-a', reading: 52.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 90 and validates bounds', () => {
    expect(checkWsHeartbeatMiss({ targetId: 'devops-26-b', reading: 108.75 }).passed).toBe(false);
    expect(() => checkWsHeartbeatMiss({ targetId: '', reading: 52.5 })).toThrow('targetId');
    expect(() => checkWsHeartbeatMiss({ targetId: 'devops-26-c', reading: -2 })).toThrow('ws_heartbeat_miss_val');
  });
});
