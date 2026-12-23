import { evaluateReportTriageSla } from '../../modules/sprint25/report-triage-sla';

describe('evaluateReportTriageSla', () => {
  it('approves nominal report_triage_sla_score values inside [1, 60] minutes', () => {
    const ok = evaluateReportTriageSla({ entityKey: 'moderation-101', observedMetric: 30.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 60 and rejects negative inputs', () => {
    const over = evaluateReportTriageSla({ entityKey: 'moderation-102', observedMetric: 74.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateReportTriageSla({ entityKey: '', observedMetric: 30.5 })).toThrow('entityKey');
    expect(() => evaluateReportTriageSla({ entityKey: 'moderation-103', observedMetric: -1 })).toThrow('report_triage_sla_score');
  });
});
