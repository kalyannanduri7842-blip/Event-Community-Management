import { verifyPrivateInviteTtl } from '../../modules/sprint100/private-invite-ttl';

describe('verifyPrivateInviteTtl', () => {
  it('passes valid private_invite_ttl_val inside [1, 7] days', () => {
    const res = verifyPrivateInviteTtl({ subjectId: 'community-100-a', measured: 4.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 7 and invalid inputs', () => {
    expect(verifyPrivateInviteTtl({ subjectId: 'community-100-b', measured: 11.0 }).passed).toBe(false);
    expect(() => verifyPrivateInviteTtl({ subjectId: '', measured: 4.0 })).toThrow('subjectId');
    expect(() => verifyPrivateInviteTtl({ subjectId: 'community-100-c', measured: -3 })).toThrow('private_invite_ttl_val');
  });
});
