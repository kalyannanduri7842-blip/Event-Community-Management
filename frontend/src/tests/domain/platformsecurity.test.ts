import { uploadMagicBytesRuleCatalog, evaluateUploadMagicBytesPolicies, scoreUploadMagicBytesPngJpegHeaderTelemetry } from '../../modules/platformsecurity/upload-magic-bytes';
import { endpointRateShieldRuleCatalog, evaluateEndpointRateShieldPolicies, scoreEndpointRateShieldLogin5PerMinTelemetry } from '../../modules/platformsecurity/endpoint-rate-shield';
import { webhookHmacReplayRuleCatalog, evaluateWebhookHmacReplayPolicies, scoreWebhookHmacReplayTimestamp300sCapTelemetry } from '../../modules/platformsecurity/webhook-hmac-replay';
import { querySortWhitelistRuleCatalog, evaluateQuerySortWhitelistPolicies, scoreQuerySortWhitelistFieldEnumBindTelemetry } from '../../modules/platformsecurity/query-sort-whitelist';
import { cspCorsHardeningRuleCatalog, evaluateCspCorsHardeningPolicies, scoreCspCorsHardeningOriginExactMatchTelemetry } from '../../modules/platformsecurity/csp-cors-hardening';

describe('EventSphere platformsecurity domain modules', () => {
  it('validates UploadMagicBytes compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of uploadMagicBytesRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateUploadMagicBytesPolicies(metrics);
    expect(passed.totalRules).toBe(uploadMagicBytesRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = uploadMagicBytesRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateUploadMagicBytesPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreUploadMagicBytesPngJpegHeaderTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates EndpointRateShield compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of endpointRateShieldRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateEndpointRateShieldPolicies(metrics);
    expect(passed.totalRules).toBe(endpointRateShieldRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = endpointRateShieldRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateEndpointRateShieldPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreEndpointRateShieldLogin5PerMinTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates WebhookHmacReplay compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of webhookHmacReplayRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateWebhookHmacReplayPolicies(metrics);
    expect(passed.totalRules).toBe(webhookHmacReplayRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = webhookHmacReplayRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateWebhookHmacReplayPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreWebhookHmacReplayTimestamp300sCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates QuerySortWhitelist compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of querySortWhitelistRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateQuerySortWhitelistPolicies(metrics);
    expect(passed.totalRules).toBe(querySortWhitelistRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = querySortWhitelistRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateQuerySortWhitelistPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreQuerySortWhitelistFieldEnumBindTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates CspCorsHardening compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of cspCorsHardeningRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateCspCorsHardeningPolicies(metrics);
    expect(passed.totalRules).toBe(cspCorsHardeningRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = cspCorsHardeningRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateCspCorsHardeningPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreCspCorsHardeningOriginExactMatchTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
