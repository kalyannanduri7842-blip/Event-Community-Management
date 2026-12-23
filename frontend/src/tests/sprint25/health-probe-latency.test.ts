import { evaluateHealthProbeLatency } from '../../modules/sprint25/health-probe-latency';

describe('evaluateHealthProbeLatency', () => {
  it('approves nominal health_probe_latency_score values inside [1, 150] ms', () => {
    const ok = evaluateHealthProbeLatency({ entityKey: 'devops-101', observedMetric: 75.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 150 and rejects negative inputs', () => {
    const over = evaluateHealthProbeLatency({ entityKey: 'devops-102', observedMetric: 187.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateHealthProbeLatency({ entityKey: '', observedMetric: 75.5 })).toThrow('entityKey');
    expect(() => evaluateHealthProbeLatency({ entityKey: 'devops-103', observedMetric: -1 })).toThrow('health_probe_latency_score');
  });
});
