import { complaintSlaQueueRuleCatalog, evaluateComplaintSlaQueuePolicies, scoreComplaintSlaQueueSeverityP0HarmTelemetry } from '../../modules/trustsafety/complaint-sla-queue';
import { auditHashChainingRuleCatalog, evaluateAuditHashChainingPolicies, scoreAuditHashChainingPrevSha256LinkTelemetry } from '../../modules/trustsafety/audit-hash-chaining';
import { impersonationShieldRuleCatalog, evaluateImpersonationShieldPolicies, scoreImpersonationShieldOfficialClubTickTelemetry } from '../../modules/trustsafety/impersonation-shield';
import { scalperBotDetectorRuleCatalog, evaluateScalperBotDetectorPolicies, scoreScalperBotDetectorUaFingerprintDupTelemetry } from '../../modules/trustsafety/scalper-bot-detector';
import { codeOfConductGateRuleCatalog, evaluateCodeOfConductGatePolicies, scoreCodeOfConductGatePledgeVersionAckTelemetry } from '../../modules/trustsafety/code-of-conduct-gate';

describe('EventSphere trustsafety domain modules', () => {
  it('validates ComplaintSlaQueue compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of complaintSlaQueueRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateComplaintSlaQueuePolicies(metrics);
    expect(passed.totalRules).toBe(complaintSlaQueueRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = complaintSlaQueueRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateComplaintSlaQueuePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreComplaintSlaQueueSeverityP0HarmTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AuditHashChaining compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of auditHashChainingRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAuditHashChainingPolicies(metrics);
    expect(passed.totalRules).toBe(auditHashChainingRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = auditHashChainingRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAuditHashChainingPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAuditHashChainingPrevSha256LinkTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ImpersonationShield compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of impersonationShieldRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateImpersonationShieldPolicies(metrics);
    expect(passed.totalRules).toBe(impersonationShieldRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = impersonationShieldRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateImpersonationShieldPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreImpersonationShieldOfficialClubTickTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ScalperBotDetector compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of scalperBotDetectorRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateScalperBotDetectorPolicies(metrics);
    expect(passed.totalRules).toBe(scalperBotDetectorRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = scalperBotDetectorRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateScalperBotDetectorPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreScalperBotDetectorUaFingerprintDupTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CodeOfConductGate compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of codeOfConductGateRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCodeOfConductGatePolicies(metrics);
    expect(passed.totalRules).toBe(codeOfConductGateRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = codeOfConductGateRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCodeOfConductGatePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCodeOfConductGatePledgeVersionAckTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
