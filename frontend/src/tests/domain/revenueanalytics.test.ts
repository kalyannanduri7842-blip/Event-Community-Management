import { registrationFunnelRuleCatalog, evaluateRegistrationFunnelPolicies, scoreRegistrationFunnelViewToStartPctTelemetry } from '../../modules/revenueanalytics/registration-funnel';
import { ticketYieldCurveRuleCatalog, evaluateTicketYieldCurvePolicies, scoreTicketYieldCurveSelloutVelocityTelemetry } from '../../modules/revenueanalytics/ticket-yield-curve';
import { attendanceShowupMlRuleCatalog, evaluateAttendanceShowupMlPolicies, scoreAttendanceShowupMlFreeVsPaidShowTelemetry } from '../../modules/revenueanalytics/attendance-showup-ml';
import { communityMauCohortRuleCatalog, evaluateCommunityMauCohortPolicies, scoreCommunityMauCohortD30StickyRatioTelemetry } from '../../modules/revenueanalytics/community-mau-cohort';
import { exportPdfCsvJobRuleCatalog, evaluateExportPdfCsvJobPolicies, scoreExportPdfCsvJobPiiRedactToggleTelemetry } from '../../modules/revenueanalytics/export-pdf-csv-job';

describe('EventSphere revenueanalytics domain modules', () => {
  it('validates RegistrationFunnel compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of registrationFunnelRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateRegistrationFunnelPolicies(metrics);
    expect(passed.totalRules).toBe(registrationFunnelRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = registrationFunnelRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateRegistrationFunnelPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreRegistrationFunnelViewToStartPctTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates TicketYieldCurve compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of ticketYieldCurveRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTicketYieldCurvePolicies(metrics);
    expect(passed.totalRules).toBe(ticketYieldCurveRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = ticketYieldCurveRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTicketYieldCurvePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTicketYieldCurveSelloutVelocityTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AttendanceShowupMl compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of attendanceShowupMlRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAttendanceShowupMlPolicies(metrics);
    expect(passed.totalRules).toBe(attendanceShowupMlRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = attendanceShowupMlRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAttendanceShowupMlPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAttendanceShowupMlFreeVsPaidShowTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CommunityMauCohort compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of communityMauCohortRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCommunityMauCohortPolicies(metrics);
    expect(passed.totalRules).toBe(communityMauCohortRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = communityMauCohortRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCommunityMauCohortPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCommunityMauCohortD30StickyRatioTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ExportPdfCsvJob compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of exportPdfCsvJobRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateExportPdfCsvJobPolicies(metrics);
    expect(passed.totalRules).toBe(exportPdfCsvJobRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = exportPdfCsvJobRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateExportPdfCsvJobPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreExportPdfCsvJobPiiRedactToggleTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
