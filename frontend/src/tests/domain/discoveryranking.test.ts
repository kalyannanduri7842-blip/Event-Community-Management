import { trendingVelocityScoreRuleCatalog, evaluateTrendingVelocityScorePolicies, scoreTrendingVelocityScoreRsvpBurstSlopeTelemetry } from '../../modules/discoveryranking/trending-velocity-score';
import { geoRadiusMatcherRuleCatalog, evaluateGeoRadiusMatcherPolicies, scoreGeoRadiusMatcherHaversineCampusTelemetry } from '../../modules/discoveryranking/geo-radius-matcher';
import { interestGraphRecRuleCatalog, evaluateInterestGraphRecPolicies, scoreInterestGraphRecClubAffinityVecTelemetry } from '../../modules/discoveryranking/interest-graph-rec';
import { searchTypoFacetRuleCatalog, evaluateSearchTypoFacetPolicies, scoreSearchTypoFacetBm25TitleBoostTelemetry } from '../../modules/discoveryranking/search-typo-facet';
import { calendarClashSolverRuleCatalog, evaluateCalendarClashSolverPolicies, scoreCalendarClashSolverSlotOverlapCheckTelemetry } from '../../modules/discoveryranking/calendar-clash-solver';

describe('EventSphere discoveryranking domain modules', () => {
  it('validates TrendingVelocityScore compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of trendingVelocityScoreRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTrendingVelocityScorePolicies(metrics);
    expect(passed.totalRules).toBe(trendingVelocityScoreRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = trendingVelocityScoreRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTrendingVelocityScorePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTrendingVelocityScoreRsvpBurstSlopeTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates GeoRadiusMatcher compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of geoRadiusMatcherRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateGeoRadiusMatcherPolicies(metrics);
    expect(passed.totalRules).toBe(geoRadiusMatcherRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = geoRadiusMatcherRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateGeoRadiusMatcherPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreGeoRadiusMatcherHaversineCampusTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates InterestGraphRec compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of interestGraphRecRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateInterestGraphRecPolicies(metrics);
    expect(passed.totalRules).toBe(interestGraphRecRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = interestGraphRecRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateInterestGraphRecPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreInterestGraphRecClubAffinityVecTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SearchTypoFacet compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of searchTypoFacetRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSearchTypoFacetPolicies(metrics);
    expect(passed.totalRules).toBe(searchTypoFacetRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = searchTypoFacetRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSearchTypoFacetPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSearchTypoFacetBm25TitleBoostTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CalendarClashSolver compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of calendarClashSolverRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCalendarClashSolverPolicies(metrics);
    expect(passed.totalRules).toBe(calendarClashSolverRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = calendarClashSolverRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCalendarClashSolverPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCalendarClashSolverSlotOverlapCheckTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
