import { clubCharterHealthRuleCatalog, evaluateClubCharterHealthPolicies, scoreClubCharterHealthActiveMemberMinTelemetry } from '../../modules/communityhub/club-charter-health';
import { joinIntakeRouterRuleCatalog, evaluateJoinIntakeRouterPolicies, scoreJoinIntakeRouterPrivateInviteCodeTelemetry } from '../../modules/communityhub/join-intake-router';
import { postRankingDecayRuleCatalog, evaluatePostRankingDecayPolicies, scorePostRankingDecayReactionVelocityTelemetry } from '../../modules/communityhub/post-ranking-decay';
import { toxicityModTriageRuleCatalog, evaluateToxicityModTriagePolicies, scoreToxicityModTriageSlurLexiconScanTelemetry } from '../../modules/communityhub/toxicity-mod-triage';
import { chapterSubgroupsRuleCatalog, evaluateChapterSubgroupsPolicies, scoreChapterSubgroupsGuildPermissionTelemetry } from '../../modules/communityhub/chapter-subgroups';

describe('EventSphere communityhub domain modules', () => {
  it('validates ClubCharterHealth compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of clubCharterHealthRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateClubCharterHealthPolicies(metrics);
    expect(passed.totalRules).toBe(clubCharterHealthRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = clubCharterHealthRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateClubCharterHealthPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreClubCharterHealthActiveMemberMinTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates JoinIntakeRouter compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of joinIntakeRouterRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateJoinIntakeRouterPolicies(metrics);
    expect(passed.totalRules).toBe(joinIntakeRouterRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = joinIntakeRouterRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateJoinIntakeRouterPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreJoinIntakeRouterPrivateInviteCodeTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PostRankingDecay compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of postRankingDecayRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePostRankingDecayPolicies(metrics);
    expect(passed.totalRules).toBe(postRankingDecayRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = postRankingDecayRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePostRankingDecayPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePostRankingDecayReactionVelocityTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ToxicityModTriage compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of toxicityModTriageRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateToxicityModTriagePolicies(metrics);
    expect(passed.totalRules).toBe(toxicityModTriageRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = toxicityModTriageRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateToxicityModTriagePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreToxicityModTriageSlurLexiconScanTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates ChapterSubgroups compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of chapterSubgroupsRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateChapterSubgroupsPolicies(metrics);
    expect(passed.totalRules).toBe(chapterSubgroupsRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = chapterSubgroupsRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateChapterSubgroupsPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreChapterSubgroupsGuildPermissionTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
