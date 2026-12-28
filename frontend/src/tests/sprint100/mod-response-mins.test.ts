import { verifyModResponseMins } from '../../modules/sprint100/mod-response-mins';

describe('verifyModResponseMins', () => {
  it('passes valid mod_response_mins_val inside [1, 45] minutes', () => {
    const res = verifyModResponseMins({ subjectId: 'community-100-a', measured: 23.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 45 and invalid inputs', () => {
    expect(verifyModResponseMins({ subjectId: 'community-100-b', measured: 56.0 }).passed).toBe(false);
    expect(() => verifyModResponseMins({ subjectId: '', measured: 23.0 })).toThrow('subjectId');
    expect(() => verifyModResponseMins({ subjectId: 'community-100-c', measured: -3 })).toThrow('mod_response_mins_val');
  });
});
