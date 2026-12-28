import { verifyTenantAuditGap } from '../../modules/sprint100/tenant-audit-gap';

describe('verifyTenantAuditGap', () => {
  it('passes valid tenant_audit_gap_val inside [0, 12] hours', () => {
    const res = verifyTenantAuditGap({ subjectId: 'admin-100-a', measured: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 12 and invalid inputs', () => {
    expect(verifyTenantAuditGap({ subjectId: 'admin-100-b', measured: 16.0 }).passed).toBe(false);
    expect(() => verifyTenantAuditGap({ subjectId: '', measured: 6.0 })).toThrow('subjectId');
    expect(() => verifyTenantAuditGap({ subjectId: 'admin-100-c', measured: -3 })).toThrow('tenant_audit_gap_val');
  });
});
