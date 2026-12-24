export interface PinBannerSlotsRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface PinBannerSlotsVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pins';
}

/**
 * Limits simultaneous pinned banners to preserve feed clarity.
 */
export function checkPinBannerSlots(req: PinBannerSlotsRequest): PinBannerSlotsVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid pin_banner_slots_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 3,
    remainingBuffer: Number((3 - adjustedValue).toFixed(2)),
    unit: 'pins',
  };
}
