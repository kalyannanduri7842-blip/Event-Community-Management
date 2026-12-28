import { verifyStompMsgLagMs } from '../../modules/sprint100/stomp-msg-lag-ms';

describe('verifyStompMsgLagMs', () => {
  it('passes valid stomp_msg_lag_ms_val inside [1, 120] ms', () => {
    const res = verifyStompMsgLagMs({ subjectId: 'devops-100-a', measured: 60.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 120 and invalid inputs', () => {
    expect(verifyStompMsgLagMs({ subjectId: 'devops-100-b', measured: 149.75 }).passed).toBe(false);
    expect(() => verifyStompMsgLagMs({ subjectId: '', measured: 60.5 })).toThrow('subjectId');
    expect(() => verifyStompMsgLagMs({ subjectId: 'devops-100-c', measured: -3 })).toThrow('stomp_msg_lag_ms_val');
  });
});
