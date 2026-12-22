import { readinessHealthGateRuleCatalog, evaluateReadinessHealthGatePolicies, scoreReadinessHealthGateMysqlPingSelect1Telemetry } from '../../modules/reliabilitysre/readiness-health-gate';
import { errorBudgetSloRuleCatalog, evaluateErrorBudgetSloPolicies, scoreErrorBudgetSloTarget999UptimeTelemetry } from '../../modules/reliabilitysre/error-budget-slo';
import { gracefulShutdownFsmRuleCatalog, evaluateGracefulShutdownFsmPolicies, scoreGracefulShutdownFsmSigtermK8sHookTelemetry } from '../../modules/reliabilitysre/graceful-shutdown-fsm';
import { backupRpoVerifyRuleCatalog, evaluateBackupRpoVerifyPolicies, scoreBackupRpoVerifyBinlogPitrCheckTelemetry } from '../../modules/reliabilitysre/backup-rpo-verify';
import { telemetryCardinalityRuleCatalog, evaluateTelemetryCardinalityPolicies, scoreTelemetryCardinalityLabelBound100Telemetry } from '../../modules/reliabilitysre/telemetry-cardinality';

describe('EventSphere reliabilitysre domain modules', () => {
  it('validates ReadinessHealthGate compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of readinessHealthGateRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateReadinessHealthGatePolicies(metrics);
    expect(passed.totalRules).toBe(readinessHealthGateRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = readinessHealthGateRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateReadinessHealthGatePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreReadinessHealthGateMysqlPingSelect1Telemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ErrorBudgetSlo compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of errorBudgetSloRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateErrorBudgetSloPolicies(metrics);
    expect(passed.totalRules).toBe(errorBudgetSloRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = errorBudgetSloRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateErrorBudgetSloPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreErrorBudgetSloTarget999UptimeTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates GracefulShutdownFsm compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of gracefulShutdownFsmRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateGracefulShutdownFsmPolicies(metrics);
    expect(passed.totalRules).toBe(gracefulShutdownFsmRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = gracefulShutdownFsmRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateGracefulShutdownFsmPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreGracefulShutdownFsmSigtermK8sHookTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates BackupRpoVerify compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of backupRpoVerifyRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateBackupRpoVerifyPolicies(metrics);
    expect(passed.totalRules).toBe(backupRpoVerifyRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = backupRpoVerifyRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateBackupRpoVerifyPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreBackupRpoVerifyBinlogPitrCheckTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates TelemetryCardinality compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of telemetryCardinalityRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTelemetryCardinalityPolicies(metrics);
    expect(passed.totalRules).toBe(telemetryCardinalityRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = telemetryCardinalityRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTelemetryCardinalityPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTelemetryCardinalityLabelBound100Telemetry(96, 120, 1)).toBeLessThan(96);
  });
});
