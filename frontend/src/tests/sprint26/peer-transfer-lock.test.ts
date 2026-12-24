import { checkPeerTransferLock } from '../../modules/sprint26/peer-transfer-lock';

describe('checkPeerTransferLock', () => {
  it('passes valid peer_transfer_lock_val readings within [6, 720] hrs_before', () => {
    const res = checkPeerTransferLock({ targetId: 'ticketing-26-a', reading: 363.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 720 and validates bounds', () => {
    expect(checkPeerTransferLock({ targetId: 'ticketing-26-b', reading: 898.5 }).passed).toBe(false);
    expect(() => checkPeerTransferLock({ targetId: '', reading: 363.0 })).toThrow('targetId');
    expect(() => checkPeerTransferLock({ targetId: 'ticketing-26-c', reading: -2 })).toThrow('peer_transfer_lock_val');
  });
});
