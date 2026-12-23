import { evaluateDwellAttendanceMin } from '../../modules/sprint25/dwell-attendance-min';

describe('evaluateDwellAttendanceMin', () => {
  it('approves nominal dwell_attendance_min_score values inside [75, 100] pct', () => {
    const ok = evaluateDwellAttendanceMin({ entityKey: 'certificates-101', observedMetric: 87.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateDwellAttendanceMin({ entityKey: 'certificates-102', observedMetric: 106.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateDwellAttendanceMin({ entityKey: '', observedMetric: 87.5 })).toThrow('entityKey');
    expect(() => evaluateDwellAttendanceMin({ entityKey: 'certificates-103', observedMetric: -1 })).toThrow('dwell_attendance_min_score');
  });
});
