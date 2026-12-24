export interface PeerTransferLockRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface PeerTransferLockVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'hrs_before';
}

/**
 * Freezes ticket ownership transfers 6h prior to gate open.
 */
export function checkPeerTransferLock(req: PeerTransferLockRequest): PeerTransferLockVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid peer_transfer_lock_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 6 && adjustedValue <= 720,
    remainingBuffer: Number((720 - adjustedValue).toFixed(2)),
    unit: 'hrs_before',
  };
}
