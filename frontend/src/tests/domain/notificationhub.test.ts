import { digestCoalesceRuleRuleCatalog, evaluateDigestCoalesceRulePolicies, scoreDigestCoalesceRuleBurstBatch5mTelemetry } from '../../modules/notificationhub/digest-coalesce-rule';
import { reminderCronCadenceRuleCatalog, evaluateReminderCronCadencePolicies, scoreReminderCronCadenceTMinus24hMailTelemetry } from '../../modules/notificationhub/reminder-cron-cadence';
import { smtpBounceCircuitRuleCatalog, evaluateSmtpBounceCircuitPolicies, scoreSmtpBounceCircuitHardBounceSuppressTelemetry } from '../../modules/notificationhub/smtp-bounce-circuit';
import { inappBellRetentionRuleCatalog, evaluateInappBellRetentionPolicies, scoreInappBellRetentionUnreadTtlPruneTelemetry } from '../../modules/notificationhub/inapp-bell-retention';
import { emergencyBroadcastRuleCatalog, evaluateEmergencyBroadcastPolicies, scoreEmergencyBroadcastEvacuationBannerTelemetry } from '../../modules/notificationhub/emergency-broadcast';

describe('EventSphere notificationhub domain modules', () => {
  it('validates DigestCoalesceRule compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of digestCoalesceRuleRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateDigestCoalesceRulePolicies(metrics);
    expect(passed.totalRules).toBe(digestCoalesceRuleRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = digestCoalesceRuleRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateDigestCoalesceRulePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreDigestCoalesceRuleBurstBatch5mTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ReminderCronCadence compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of reminderCronCadenceRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateReminderCronCadencePolicies(metrics);
    expect(passed.totalRules).toBe(reminderCronCadenceRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = reminderCronCadenceRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateReminderCronCadencePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreReminderCronCadenceTMinus24hMailTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SmtpBounceCircuit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of smtpBounceCircuitRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSmtpBounceCircuitPolicies(metrics);
    expect(passed.totalRules).toBe(smtpBounceCircuitRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = smtpBounceCircuitRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSmtpBounceCircuitPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSmtpBounceCircuitHardBounceSuppressTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates InappBellRetention compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of inappBellRetentionRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateInappBellRetentionPolicies(metrics);
    expect(passed.totalRules).toBe(inappBellRetentionRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = inappBellRetentionRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateInappBellRetentionPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreInappBellRetentionUnreadTtlPruneTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates EmergencyBroadcast compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of emergencyBroadcastRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateEmergencyBroadcastPolicies(metrics);
    expect(passed.totalRules).toBe(emergencyBroadcastRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = emergencyBroadcastRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateEmergencyBroadcastPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreEmergencyBroadcastEvacuationBannerTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
