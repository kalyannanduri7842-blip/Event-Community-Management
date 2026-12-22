import { cocurricularCreditRuleCatalog, evaluateCocurricularCreditPolicies, scoreCocurricularCreditVerifiedHrsSumTelemetry } from '../../modules/memberexperience/cocurricular-credit';
import { savedEventAlertsRuleCatalog, evaluateSavedEventAlertsPolicies, scoreSavedEventAlertsLowTicketNudgeTelemetry } from '../../modules/memberexperience/saved-event-alerts';
import { ticketWalletVaultRuleCatalog, evaluateTicketWalletVaultPolicies, scoreTicketWalletVaultOfflineQrCacheTelemetry } from '../../modules/memberexperience/ticket-wallet-vault';
import { memberProfilePrefsRuleCatalog, evaluateMemberProfilePrefsPolicies, scoreMemberProfilePrefsAccessibilityNeedTelemetry } from '../../modules/memberexperience/member-profile-prefs';
import { peerNetworkingOptRuleCatalog, evaluatePeerNetworkingOptPolicies, scorePeerNetworkingOptOptedInMatchTelemetry } from '../../modules/memberexperience/peer-networking-opt';

describe('EventSphere memberexperience domain modules', () => {
  it('validates CocurricularCredit compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of cocurricularCreditRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCocurricularCreditPolicies(metrics);
    expect(passed.totalRules).toBe(cocurricularCreditRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = cocurricularCreditRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCocurricularCreditPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCocurricularCreditVerifiedHrsSumTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SavedEventAlerts compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of savedEventAlertsRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSavedEventAlertsPolicies(metrics);
    expect(passed.totalRules).toBe(savedEventAlertsRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = savedEventAlertsRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSavedEventAlertsPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSavedEventAlertsLowTicketNudgeTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates TicketWalletVault compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of ticketWalletVaultRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTicketWalletVaultPolicies(metrics);
    expect(passed.totalRules).toBe(ticketWalletVaultRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = ticketWalletVaultRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTicketWalletVaultPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTicketWalletVaultOfflineQrCacheTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates MemberProfilePrefs compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of memberProfilePrefsRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateMemberProfilePrefsPolicies(metrics);
    expect(passed.totalRules).toBe(memberProfilePrefsRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = memberProfilePrefsRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateMemberProfilePrefsPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreMemberProfilePrefsAccessibilityNeedTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PeerNetworkingOpt compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of peerNetworkingOptRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePeerNetworkingOptPolicies(metrics);
    expect(passed.totalRules).toBe(peerNetworkingOptRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = peerNetworkingOptRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePeerNetworkingOptPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePeerNetworkingOptOptedInMatchTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
