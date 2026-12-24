export interface QrEpochRotationRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface QrEpochRotationVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'hours';
}

/**
 * Rotates HMAC ticket epoch keys cleanly inside 24h-168h.
 */
export function checkQrEpochRotation(req: QrEpochRotationRequest): QrEpochRotationVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid qr_epoch_rotation_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 24 && adjustedValue <= 168,
    remainingBuffer: Number((168 - adjustedValue).toFixed(2)),
    unit: 'hours',
  };
}
