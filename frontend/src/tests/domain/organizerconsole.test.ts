import { organizerKpiRollupRuleCatalog, evaluateOrganizerKpiRollupPolicies, scoreOrganizerKpiRollupGrossNetRevTelemetry } from '../../modules/organizerconsole/organizer-kpi-rollup';
import { sponsorBoothRoiRuleCatalog, evaluateSponsorBoothRoiPolicies, scoreSponsorBoothRoiBadgeScanLeadsTelemetry } from '../../modules/organizerconsole/sponsor-booth-roi';
import { budgetVarianceLogRuleCatalog, evaluateBudgetVarianceLogPolicies, scoreBudgetVarianceLogVenueAvCommitTelemetry } from '../../modules/organizerconsole/budget-variance-log';
import { speakerTravelOpsRuleCatalog, evaluateSpeakerTravelOpsPolicies, scoreSpeakerTravelOpsAvSlideReceivedTelemetry } from '../../modules/organizerconsole/speaker-travel-ops';
import { postEventDebriefRuleCatalog, evaluatePostEventDebriefPolicies, scorePostEventDebriefFeedbackSentimentTelemetry } from '../../modules/organizerconsole/post-event-debrief';

describe('EventSphere organizerconsole domain modules', () => {
  it('validates OrganizerKpiRollup compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of organizerKpiRollupRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateOrganizerKpiRollupPolicies(metrics);
    expect(passed.totalRules).toBe(organizerKpiRollupRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = organizerKpiRollupRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateOrganizerKpiRollupPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreOrganizerKpiRollupGrossNetRevTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SponsorBoothRoi compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of sponsorBoothRoiRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSponsorBoothRoiPolicies(metrics);
    expect(passed.totalRules).toBe(sponsorBoothRoiRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = sponsorBoothRoiRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSponsorBoothRoiPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSponsorBoothRoiBadgeScanLeadsTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates BudgetVarianceLog compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of budgetVarianceLogRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateBudgetVarianceLogPolicies(metrics);
    expect(passed.totalRules).toBe(budgetVarianceLogRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = budgetVarianceLogRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateBudgetVarianceLogPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreBudgetVarianceLogVenueAvCommitTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SpeakerTravelOps compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of speakerTravelOpsRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSpeakerTravelOpsPolicies(metrics);
    expect(passed.totalRules).toBe(speakerTravelOpsRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = speakerTravelOpsRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSpeakerTravelOpsPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSpeakerTravelOpsAvSlideReceivedTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PostEventDebrief compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of postEventDebriefRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePostEventDebriefPolicies(metrics);
    expect(passed.totalRules).toBe(postEventDebriefRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = postEventDebriefRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePostEventDebriefPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePostEventDebriefFeedbackSentimentTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
