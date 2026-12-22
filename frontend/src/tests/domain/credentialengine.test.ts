import { credentialHashMintRuleCatalog, evaluateCredentialHashMintPolicies, scoreCredentialHashMintMerkleBatchSealTelemetry } from '../../modules/credentialengine/credential-hash-mint';
import { attendanceGateCheckRuleCatalog, evaluateAttendanceGateCheckPolicies, scoreAttendanceGateCheckMinDwellPct75Telemetry } from '../../modules/credentialengine/attendance-gate-check';
import { pdfLayoutMetricsRuleCatalog, evaluatePdfLayoutMetricsPolicies, scorePdfLayoutMetricsSafeMarginMmTelemetry } from '../../modules/credentialengine/pdf-layout-metrics';
import { revocationCrlSyncRuleCatalog, evaluateRevocationCrlSyncPolicies, scoreRevocationCrlSyncMisconductRevokeTelemetry } from '../../modules/credentialengine/revocation-crl-sync';
import { openbadgeAssertionRuleCatalog, evaluateOpenbadgeAssertionPolicies, scoreOpenbadgeAssertionIssuerDidJsonldTelemetry } from '../../modules/credentialengine/openbadge-assertion';

describe('EventSphere credentialengine domain modules', () => {
  it('validates CredentialHashMint compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of credentialHashMintRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCredentialHashMintPolicies(metrics);
    expect(passed.totalRules).toBe(credentialHashMintRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = credentialHashMintRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCredentialHashMintPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCredentialHashMintMerkleBatchSealTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AttendanceGateCheck compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of attendanceGateCheckRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAttendanceGateCheckPolicies(metrics);
    expect(passed.totalRules).toBe(attendanceGateCheckRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = attendanceGateCheckRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAttendanceGateCheckPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAttendanceGateCheckMinDwellPct75Telemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PdfLayoutMetrics compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of pdfLayoutMetricsRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePdfLayoutMetricsPolicies(metrics);
    expect(passed.totalRules).toBe(pdfLayoutMetricsRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = pdfLayoutMetricsRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePdfLayoutMetricsPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePdfLayoutMetricsSafeMarginMmTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates RevocationCrlSync compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of revocationCrlSyncRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateRevocationCrlSyncPolicies(metrics);
    expect(passed.totalRules).toBe(revocationCrlSyncRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = revocationCrlSyncRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateRevocationCrlSyncPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreRevocationCrlSyncMisconductRevokeTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates OpenbadgeAssertion compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of openbadgeAssertionRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateOpenbadgeAssertionPolicies(metrics);
    expect(passed.totalRules).toBe(openbadgeAssertionRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = openbadgeAssertionRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateOpenbadgeAssertionPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreOpenbadgeAssertionIssuerDidJsonldTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
