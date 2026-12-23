import { evaluateQrScanLatency } from '../../modules/sprint25/qr-scan-latency';

describe('evaluateQrScanLatency', () => {
  it('approves nominal qr_scan_latency_score values inside [5, 250] ms', () => {
    const ok = evaluateQrScanLatency({ entityKey: 'attendance-101', observedMetric: 127.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 250 and rejects negative inputs', () => {
    const over = evaluateQrScanLatency({ entityKey: 'attendance-102', observedMetric: 311.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateQrScanLatency({ entityKey: '', observedMetric: 127.5 })).toThrow('entityKey');
    expect(() => evaluateQrScanLatency({ entityKey: 'attendance-103', observedMetric: -1 })).toThrow('qr_scan_latency_score');
  });
});
