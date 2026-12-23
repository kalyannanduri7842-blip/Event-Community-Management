import { evaluateKioskQueueDepth } from '../../modules/sprint25/kiosk-queue-depth';

describe('evaluateKioskQueueDepth', () => {
  it('approves nominal kiosk_queue_depth_score values inside [0, 45] queued_guests', () => {
    const ok = evaluateKioskQueueDepth({ entityKey: 'attendance-101', observedMetric: 22.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 45 and rejects negative inputs', () => {
    const over = evaluateKioskQueueDepth({ entityKey: 'attendance-102', observedMetric: 56.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateKioskQueueDepth({ entityKey: '', observedMetric: 22.5 })).toThrow('entityKey');
    expect(() => evaluateKioskQueueDepth({ entityKey: 'attendance-103', observedMetric: -1 })).toThrow('kiosk_queue_depth_score');
  });
});
