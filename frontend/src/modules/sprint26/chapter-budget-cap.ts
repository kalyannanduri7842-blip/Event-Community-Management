export interface ChapterBudgetCapRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface ChapterBudgetCapVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'inr';
}

/**
 * Flags single expense claims needing faculty treasurer countersign.
 */
export function checkChapterBudgetCap(req: ChapterBudgetCapRequest): ChapterBudgetCapVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid chapter_budget_cap_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 100 && adjustedValue <= 50000,
    remainingBuffer: Number((50000 - adjustedValue).toFixed(2)),
    unit: 'inr',
  };
}
