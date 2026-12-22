import { adminApprovalSlaRuleCatalog, evaluateAdminApprovalSlaPolicies, scoreAdminApprovalSlaFireNocCheckTelemetry } from '../../modules/eventlifecycle/admin-approval-sla';
import { posterAssetAuditRuleCatalog, evaluatePosterAssetAuditPolicies, scorePosterAssetAuditResolutionDpiMinTelemetry } from '../../modules/eventlifecycle/poster-asset-audit';
import { scheduleTrackBuilderRuleCatalog, evaluateScheduleTrackBuilderPolicies, scoreScheduleTrackBuilderMultiStageSyncTelemetry } from '../../modules/eventlifecycle/schedule-track-builder';
import { capacityWaitlistFsmRuleCatalog, evaluateCapacityWaitlistFsmPolicies, scoreCapacityWaitlistFsmHardFireCapTelemetry } from '../../modules/eventlifecycle/capacity-waitlist-fsm';
import { venueHazardReadinessRuleCatalog, evaluateVenueHazardReadinessPolicies, scoreVenueHazardReadinessAvMicCheckTelemetry } from '../../modules/eventlifecycle/venue-hazard-readiness';

describe('EventSphere eventlifecycle domain modules', () => {
  it('validates AdminApprovalSla compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of adminApprovalSlaRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAdminApprovalSlaPolicies(metrics);
    expect(passed.totalRules).toBe(adminApprovalSlaRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = adminApprovalSlaRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAdminApprovalSlaPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAdminApprovalSlaFireNocCheckTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PosterAssetAudit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of posterAssetAuditRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePosterAssetAuditPolicies(metrics);
    expect(passed.totalRules).toBe(posterAssetAuditRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = posterAssetAuditRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePosterAssetAuditPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePosterAssetAuditResolutionDpiMinTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ScheduleTrackBuilder compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of scheduleTrackBuilderRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateScheduleTrackBuilderPolicies(metrics);
    expect(passed.totalRules).toBe(scheduleTrackBuilderRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = scheduleTrackBuilderRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateScheduleTrackBuilderPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreScheduleTrackBuilderMultiStageSyncTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CapacityWaitlistFsm compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of capacityWaitlistFsmRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCapacityWaitlistFsmPolicies(metrics);
    expect(passed.totalRules).toBe(capacityWaitlistFsmRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = capacityWaitlistFsmRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCapacityWaitlistFsmPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCapacityWaitlistFsmHardFireCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates VenueHazardReadiness compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of venueHazardReadinessRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateVenueHazardReadinessPolicies(metrics);
    expect(passed.totalRules).toBe(venueHazardReadinessRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = venueHazardReadinessRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateVenueHazardReadinessPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreVenueHazardReadinessAvMicCheckTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
