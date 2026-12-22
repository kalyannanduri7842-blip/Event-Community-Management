import { hmacTokenSignerRuleCatalog, evaluateHmacTokenSignerPolicies, scoreHmacTokenSignerNonceEntropy256Telemetry } from '../../modules/qrcheckin/hmac-token-signer';
import { duplicateScanLockRuleCatalog, evaluateDuplicateScanLockPolicies, scoreDuplicateScanLockAtomicRedeemFlagTelemetry } from '../../modules/qrcheckin/duplicate-scan-lock';
import { gateThroughputSimRuleCatalog, evaluateGateThroughputSimPolicies, scoreGateThroughputSimScannerLaneTpsTelemetry } from '../../modules/qrcheckin/gate-throughput-sim';
import { manualOverrideAuditRuleCatalog, evaluateManualOverrideAuditPolicies, scoreManualOverrideAuditGovIdFallbackTelemetry } from '../../modules/qrcheckin/manual-override-audit';
import { sessionTrackCheckinRuleCatalog, evaluateSessionTrackCheckinPolicies, scoreSessionTrackCheckinWorkshopLabCapTelemetry } from '../../modules/qrcheckin/session-track-checkin';

describe('EventSphere qrcheckin domain modules', () => {
  it('validates HmacTokenSigner compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of hmacTokenSignerRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateHmacTokenSignerPolicies(metrics);
    expect(passed.totalRules).toBe(hmacTokenSignerRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = hmacTokenSignerRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateHmacTokenSignerPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreHmacTokenSignerNonceEntropy256Telemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates DuplicateScanLock compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of duplicateScanLockRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateDuplicateScanLockPolicies(metrics);
    expect(passed.totalRules).toBe(duplicateScanLockRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = duplicateScanLockRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateDuplicateScanLockPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreDuplicateScanLockAtomicRedeemFlagTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates GateThroughputSim compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of gateThroughputSimRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateGateThroughputSimPolicies(metrics);
    expect(passed.totalRules).toBe(gateThroughputSimRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = gateThroughputSimRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateGateThroughputSimPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreGateThroughputSimScannerLaneTpsTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ManualOverrideAudit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of manualOverrideAuditRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateManualOverrideAuditPolicies(metrics);
    expect(passed.totalRules).toBe(manualOverrideAuditRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = manualOverrideAuditRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateManualOverrideAuditPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreManualOverrideAuditGovIdFallbackTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SessionTrackCheckin compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of sessionTrackCheckinRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSessionTrackCheckinPolicies(metrics);
    expect(passed.totalRules).toBe(sessionTrackCheckinRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = sessionTrackCheckinRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSessionTrackCheckinPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSessionTrackCheckinWorkshopLabCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
