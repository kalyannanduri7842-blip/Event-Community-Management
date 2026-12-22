import { tenantQuotaGuardRuleCatalog, evaluateTenantQuotaGuardPolicies, scoreTenantQuotaGuardMonthlyEventCapTelemetry } from '../../modules/platformgovernance/tenant-quota-guard';
import { categoryTaxonomyRuleCatalog, evaluateCategoryTaxonomyPolicies, scoreCategoryTaxonomySlugCanonicalTelemetry } from '../../modules/platformgovernance/category-taxonomy';
import { approvalBacklogKpiRuleCatalog, evaluateApprovalBacklogKpiPolicies, scoreApprovalBacklogKpiMedianReviewHrsTelemetry } from '../../modules/platformgovernance/approval-backlog-kpi';
import { payoutReconAuditRuleCatalog, evaluatePayoutReconAuditPolicies, scorePayoutReconAuditGatewaySettlementTelemetry } from '../../modules/platformgovernance/payout-recon-audit';
import { systemSloMonitorRuleCatalog, evaluateSystemSloMonitorPolicies, scoreSystemSloMonitorApiP99LatencyTelemetry } from '../../modules/platformgovernance/system-slo-monitor';

describe('EventSphere platformgovernance domain modules', () => {
  it('validates TenantQuotaGuard compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of tenantQuotaGuardRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTenantQuotaGuardPolicies(metrics);
    expect(passed.totalRules).toBe(tenantQuotaGuardRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = tenantQuotaGuardRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTenantQuotaGuardPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTenantQuotaGuardMonthlyEventCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CategoryTaxonomy compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of categoryTaxonomyRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCategoryTaxonomyPolicies(metrics);
    expect(passed.totalRules).toBe(categoryTaxonomyRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = categoryTaxonomyRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCategoryTaxonomyPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCategoryTaxonomySlugCanonicalTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ApprovalBacklogKpi compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of approvalBacklogKpiRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateApprovalBacklogKpiPolicies(metrics);
    expect(passed.totalRules).toBe(approvalBacklogKpiRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = approvalBacklogKpiRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateApprovalBacklogKpiPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreApprovalBacklogKpiMedianReviewHrsTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PayoutReconAudit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of payoutReconAuditRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePayoutReconAuditPolicies(metrics);
    expect(passed.totalRules).toBe(payoutReconAuditRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = payoutReconAuditRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePayoutReconAuditPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePayoutReconAuditGatewaySettlementTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SystemSloMonitor compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of systemSloMonitorRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSystemSloMonitorPolicies(metrics);
    expect(passed.totalRules).toBe(systemSloMonitorRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = systemSloMonitorRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSystemSloMonitorPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSystemSloMonitorApiP99LatencyTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
