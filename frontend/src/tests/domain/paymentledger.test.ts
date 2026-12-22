import { idempotentCheckoutRuleCatalog, evaluateIdempotentCheckoutPolicies, scoreIdempotentCheckoutIdempotencySha256Telemetry } from '../../modules/paymentledger/idempotent-checkout';
import { refundWindowPolicyRuleCatalog, evaluateRefundWindowPolicyPolicies, scoreRefundWindowPolicyTierCutoff48hTelemetry } from '../../modules/paymentledger/refund-window-policy';
import { organizerPayoutSplitRuleCatalog, evaluateOrganizerPayoutSplitPolicies, scoreOrganizerPayoutSplitPlatformFeePctTelemetry } from '../../modules/paymentledger/organizer-payout-split';
import { sponsorshipInvoiceRuleCatalog, evaluateSponsorshipInvoicePolicies, scoreSponsorshipInvoiceTierPlatinumNetTelemetry } from '../../modules/paymentledger/sponsorship-invoice';
import { fraudVelocityGuardRuleCatalog, evaluateFraudVelocityGuardPolicies, scoreFraudVelocityGuardCardBinBurstTelemetry } from '../../modules/paymentledger/fraud-velocity-guard';

describe('EventSphere paymentledger domain modules', () => {
  it('validates IdempotentCheckout compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of idempotentCheckoutRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateIdempotentCheckoutPolicies(metrics);
    expect(passed.totalRules).toBe(idempotentCheckoutRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = idempotentCheckoutRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateIdempotentCheckoutPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreIdempotentCheckoutIdempotencySha256Telemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates RefundWindowPolicy compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of refundWindowPolicyRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateRefundWindowPolicyPolicies(metrics);
    expect(passed.totalRules).toBe(refundWindowPolicyRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = refundWindowPolicyRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateRefundWindowPolicyPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreRefundWindowPolicyTierCutoff48hTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates OrganizerPayoutSplit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of organizerPayoutSplitRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateOrganizerPayoutSplitPolicies(metrics);
    expect(passed.totalRules).toBe(organizerPayoutSplitRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = organizerPayoutSplitRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateOrganizerPayoutSplitPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreOrganizerPayoutSplitPlatformFeePctTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SponsorshipInvoice compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of sponsorshipInvoiceRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSponsorshipInvoicePolicies(metrics);
    expect(passed.totalRules).toBe(sponsorshipInvoiceRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = sponsorshipInvoiceRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSponsorshipInvoicePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSponsorshipInvoiceTierPlatinumNetTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates FraudVelocityGuard compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of fraudVelocityGuardRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateFraudVelocityGuardPolicies(metrics);
    expect(passed.totalRules).toBe(fraudVelocityGuardRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = fraudVelocityGuardRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateFraudVelocityGuardPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreFraudVelocityGuardCardBinBurstTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
