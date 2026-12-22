import { optimisticSeatLockRuleCatalog, evaluateOptimisticSeatLockPolicies, scoreOptimisticSeatLockVersionCasRetryTelemetry } from '../../modules/ticketinginventory/optimistic-seat-lock';
import { dynamicTierPricingRuleCatalog, evaluateDynamicTierPricingPolicies, scoreDynamicTierPricingEarlyBirdCutoffTelemetry } from '../../modules/ticketinginventory/dynamic-tier-pricing';
import { promoCouponEngineRuleCatalog, evaluatePromoCouponEnginePolicies, scorePromoCouponEngineSponsorCodeCapTelemetry } from '../../modules/ticketinginventory/promo-coupon-engine';
import { groupBookingRosterRuleCatalog, evaluateGroupBookingRosterPolicies, scoreGroupBookingRosterTeamLeadPayerTelemetry } from '../../modules/ticketinginventory/group-booking-roster';
import { waitlistLotteryDrawRuleCatalog, evaluateWaitlistLotteryDrawPolicies, scoreWaitlistLotteryDrawWeightedFairSeedTelemetry } from '../../modules/ticketinginventory/waitlist-lottery-draw';

describe('EventSphere ticketinginventory domain modules', () => {
  it('validates OptimisticSeatLock compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of optimisticSeatLockRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateOptimisticSeatLockPolicies(metrics);
    expect(passed.totalRules).toBe(optimisticSeatLockRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = optimisticSeatLockRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateOptimisticSeatLockPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreOptimisticSeatLockVersionCasRetryTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates DynamicTierPricing compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of dynamicTierPricingRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateDynamicTierPricingPolicies(metrics);
    expect(passed.totalRules).toBe(dynamicTierPricingRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = dynamicTierPricingRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateDynamicTierPricingPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreDynamicTierPricingEarlyBirdCutoffTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PromoCouponEngine compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of promoCouponEngineRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePromoCouponEnginePolicies(metrics);
    expect(passed.totalRules).toBe(promoCouponEngineRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = promoCouponEngineRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePromoCouponEnginePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePromoCouponEngineSponsorCodeCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates GroupBookingRoster compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of groupBookingRosterRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateGroupBookingRosterPolicies(metrics);
    expect(passed.totalRules).toBe(groupBookingRosterRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = groupBookingRosterRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateGroupBookingRosterPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreGroupBookingRosterTeamLeadPayerTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates WaitlistLotteryDraw compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of waitlistLotteryDrawRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateWaitlistLotteryDrawPolicies(metrics);
    expect(passed.totalRules).toBe(waitlistLotteryDrawRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = waitlistLotteryDrawRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateWaitlistLotteryDrawPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreWaitlistLotteryDrawWeightedFairSeedTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
