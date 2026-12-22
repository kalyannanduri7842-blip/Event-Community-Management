import { rbacScopeMatrixRuleCatalog, evaluateRbacScopeMatrixPolicies, scoreRbacScopeMatrixSuperAdminAclTelemetry } from '../../modules/identitygovernance/rbac-scope-matrix';
import { jwtRefreshRotationRuleCatalog, evaluateJwtRefreshRotationPolicies, scoreJwtRefreshRotationTokenFamilyRevTelemetry } from '../../modules/identitygovernance/jwt-refresh-rotation';
import { campusDomainSsoRuleCatalog, evaluateCampusDomainSsoPolicies, scoreCampusDomainSsoEduDomainVerifyTelemetry } from '../../modules/identitygovernance/campus-domain-sso';
import { accountLockoutGuardRuleCatalog, evaluateAccountLockoutGuardPolicies, scoreAccountLockoutGuardBruteWindowIpTelemetry } from '../../modules/identitygovernance/account-lockout-guard';
import { gdprConsentVaultRuleCatalog, evaluateGdprConsentVaultPolicies, scoreGdprConsentVaultPiiMaskHashTelemetry } from '../../modules/identitygovernance/gdpr-consent-vault';

describe('EventSphere identitygovernance domain modules', () => {
  it('validates RbacScopeMatrix compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of rbacScopeMatrixRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateRbacScopeMatrixPolicies(metrics);
    expect(passed.totalRules).toBe(rbacScopeMatrixRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = rbacScopeMatrixRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateRbacScopeMatrixPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreRbacScopeMatrixSuperAdminAclTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates JwtRefreshRotation compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of jwtRefreshRotationRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateJwtRefreshRotationPolicies(metrics);
    expect(passed.totalRules).toBe(jwtRefreshRotationRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = jwtRefreshRotationRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateJwtRefreshRotationPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreJwtRefreshRotationTokenFamilyRevTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CampusDomainSso compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of campusDomainSsoRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCampusDomainSsoPolicies(metrics);
    expect(passed.totalRules).toBe(campusDomainSsoRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = campusDomainSsoRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCampusDomainSsoPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCampusDomainSsoEduDomainVerifyTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AccountLockoutGuard compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of accountLockoutGuardRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAccountLockoutGuardPolicies(metrics);
    expect(passed.totalRules).toBe(accountLockoutGuardRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = accountLockoutGuardRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAccountLockoutGuardPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAccountLockoutGuardBruteWindowIpTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates GdprConsentVault compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of gdprConsentVaultRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateGdprConsentVaultPolicies(metrics);
    expect(passed.totalRules).toBe(gdprConsentVaultRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = gdprConsentVaultRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateGdprConsentVaultPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreGdprConsentVaultPiiMaskHashTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
