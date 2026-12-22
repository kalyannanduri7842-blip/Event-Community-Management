import { teamRosterRulesRuleCatalog, evaluateTeamRosterRulesPolicies, scoreTeamRosterRulesMinMaxSize24Telemetry } from '../../modules/competitionengine/team-roster-rules';
import { judgeZscoreNormRuleCatalog, evaluateJudgeZscoreNormPolicies, scoreJudgeZscoreNormHarshJudgeBiasTelemetry } from '../../modules/competitionengine/judge-zscore-norm';
import { submissionCutoffFsmRuleCatalog, evaluateSubmissionCutoffFsmPolicies, scoreSubmissionCutoffFsmDevpostZipHashTelemetry } from '../../modules/competitionengine/submission-cutoff-fsm';
import { mentorQueueBookingRuleCatalog, evaluateMentorQueueBookingPolicies, scoreMentorQueueBookingSlot15mRoundTelemetry } from '../../modules/competitionengine/mentor-queue-booking';
import { prizeDisbursementRuleCatalog, evaluatePrizeDisbursementPolicies, scorePrizeDisbursementTeamSplitEqualTelemetry } from '../../modules/competitionengine/prize-disbursement';

describe('EventSphere competitionengine domain modules', () => {
  it('validates TeamRosterRules compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of teamRosterRulesRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTeamRosterRulesPolicies(metrics);
    expect(passed.totalRules).toBe(teamRosterRulesRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = teamRosterRulesRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTeamRosterRulesPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTeamRosterRulesMinMaxSize24Telemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates JudgeZscoreNorm compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of judgeZscoreNormRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateJudgeZscoreNormPolicies(metrics);
    expect(passed.totalRules).toBe(judgeZscoreNormRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = judgeZscoreNormRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateJudgeZscoreNormPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreJudgeZscoreNormHarshJudgeBiasTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SubmissionCutoffFsm compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of submissionCutoffFsmRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSubmissionCutoffFsmPolicies(metrics);
    expect(passed.totalRules).toBe(submissionCutoffFsmRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = submissionCutoffFsmRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSubmissionCutoffFsmPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSubmissionCutoffFsmDevpostZipHashTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates MentorQueueBooking compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of mentorQueueBookingRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateMentorQueueBookingPolicies(metrics);
    expect(passed.totalRules).toBe(mentorQueueBookingRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = mentorQueueBookingRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateMentorQueueBookingPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreMentorQueueBookingSlot15mRoundTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PrizeDisbursement compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of prizeDisbursementRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePrizeDisbursementPolicies(metrics);
    expect(passed.totalRules).toBe(prizeDisbursementRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = prizeDisbursementRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePrizeDisbursementPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePrizeDisbursementTeamSplitEqualTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
