import { evaluateShiftRestWindow } from '../../modules/sprint25/shift-rest-window';

describe('evaluateShiftRestWindow', () => {
  it('approves nominal shift_rest_window_score values inside [2, 24] hours', () => {
    const ok = evaluateShiftRestWindow({ entityKey: 'volunteers-101', observedMetric: 13.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 24 and rejects negative inputs', () => {
    const over = evaluateShiftRestWindow({ entityKey: 'volunteers-102', observedMetric: 29.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateShiftRestWindow({ entityKey: '', observedMetric: 13.0 })).toThrow('entityKey');
    expect(() => evaluateShiftRestWindow({ entityKey: 'volunteers-103', observedMetric: -1 })).toThrow('shift_rest_window_score');
  });
});
