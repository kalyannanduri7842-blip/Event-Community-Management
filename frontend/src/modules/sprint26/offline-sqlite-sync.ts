export interface OfflineSqliteSyncRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface OfflineSqliteSyncVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'sec_sync';
}

/**
 * Ensures intermittently offline gates flush check-ins rapidly.
 */
export function checkOfflineSqliteSync(req: OfflineSqliteSyncRequest): OfflineSqliteSyncVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid offline_sqlite_sync_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 60,
    remainingBuffer: Number((60 - adjustedValue).toFixed(2)),
    unit: 'sec_sync',
  };
}
