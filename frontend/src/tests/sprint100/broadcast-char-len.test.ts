import { verifyBroadcastCharLen } from '../../modules/sprint100/broadcast-char-len';

describe('verifyBroadcastCharLen', () => {
  it('passes valid broadcast_char_len_val inside [10, 240] chars', () => {
    const res = verifyBroadcastCharLen({ subjectId: 'messaging-100-a', measured: 125.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 240 and invalid inputs', () => {
    expect(verifyBroadcastCharLen({ subjectId: 'messaging-100-b', measured: 297.5 }).passed).toBe(false);
    expect(() => verifyBroadcastCharLen({ subjectId: '', measured: 125.0 })).toThrow('subjectId');
    expect(() => verifyBroadcastCharLen({ subjectId: 'messaging-100-c', measured: -3 })).toThrow('broadcast_char_len_val');
  });
});
