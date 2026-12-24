export interface AvRehearsalLeadRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface AvRehearsalLeadVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'hrs_prior';
}

/**
 * Requires final slide decks uploaded >=12h before session.
 */
export function checkAvRehearsalLead(req: AvRehearsalLeadRequest): AvRehearsalLeadVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid av_rehearsal_lead_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 12 && adjustedValue <= 168,
    remainingBuffer: Number((168 - adjustedValue).toFixed(2)),
    unit: 'hrs_prior',
  };
}
