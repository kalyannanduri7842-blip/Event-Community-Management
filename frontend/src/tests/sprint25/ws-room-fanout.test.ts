import { evaluateWsRoomFanout } from '../../modules/sprint25/ws-room-fanout';

describe('evaluateWsRoomFanout', () => {
  it('approves nominal ws_room_fanout_score values inside [1, 2000] sockets', () => {
    const ok = evaluateWsRoomFanout({ entityKey: 'messaging-101', observedMetric: 1000.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 2000 and rejects negative inputs', () => {
    const over = evaluateWsRoomFanout({ entityKey: 'messaging-102', observedMetric: 2499.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateWsRoomFanout({ entityKey: '', observedMetric: 1000.5 })).toThrow('entityKey');
    expect(() => evaluateWsRoomFanout({ entityKey: 'messaging-103', observedMetric: -1 })).toThrow('ws_room_fanout_score');
  });
});
