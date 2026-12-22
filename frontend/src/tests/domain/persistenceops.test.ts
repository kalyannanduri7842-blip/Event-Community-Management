import { lockContentionPlanRuleCatalog, evaluateLockContentionPlanPolicies, scoreLockContentionPlanPessimisticWriteTelemetry } from '../../modules/persistenceops/lock-contention-plan';
import { flywayDriftCheckRuleCatalog, evaluateFlywayDriftCheckPolicies, scoreFlywayDriftCheckChecksumImmutableTelemetry } from '../../modules/persistenceops/flyway-drift-check';
import { mysqlPoolSizingRuleCatalog, evaluateMysqlPoolSizingPolicies, scoreMysqlPoolSizingHikariMaxActiveTelemetry } from '../../modules/persistenceops/mysql-pool-sizing';
import { partitionRetentionRuleCatalog, evaluatePartitionRetentionPolicies, scorePartitionRetentionMonthlyRangeDropTelemetry } from '../../modules/persistenceops/partition-retention';
import { softDeleteCascadeRuleCatalog, evaluateSoftDeleteCascadePolicies, scoreSoftDeleteCascadeDeletedAtFilterTelemetry } from '../../modules/persistenceops/soft-delete-cascade';

describe('EventSphere persistenceops domain modules', () => {
  it('validates LockContentionPlan compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of lockContentionPlanRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateLockContentionPlanPolicies(metrics);
    expect(passed.totalRules).toBe(lockContentionPlanRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = lockContentionPlanRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateLockContentionPlanPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreLockContentionPlanPessimisticWriteTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates FlywayDriftCheck compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of flywayDriftCheckRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateFlywayDriftCheckPolicies(metrics);
    expect(passed.totalRules).toBe(flywayDriftCheckRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = flywayDriftCheckRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateFlywayDriftCheckPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreFlywayDriftCheckChecksumImmutableTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates MysqlPoolSizing compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of mysqlPoolSizingRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateMysqlPoolSizingPolicies(metrics);
    expect(passed.totalRules).toBe(mysqlPoolSizingRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = mysqlPoolSizingRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateMysqlPoolSizingPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreMysqlPoolSizingHikariMaxActiveTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates PartitionRetention compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of partitionRetentionRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluatePartitionRetentionPolicies(metrics);
    expect(passed.totalRules).toBe(partitionRetentionRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = partitionRetentionRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluatePartitionRetentionPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scorePartitionRetentionMonthlyRangeDropTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates SoftDeleteCascade compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of softDeleteCascadeRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateSoftDeleteCascadePolicies(metrics);
    expect(passed.totalRules).toBe(softDeleteCascadeRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = softDeleteCascadeRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateSoftDeleteCascadePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreSoftDeleteCascadeDeletedAtFilterTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
