export interface WsHeartbeatMissRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface WsHeartbeatMissVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'seconds';
}

/**
 * Reclaims stale idle WebSocket connections within 90s.
 */
export function checkWsHeartbeatMiss(req: WsHeartbeatMissRequest): WsHeartbeatMissVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid ws_heartbeat_miss_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 15 && adjustedValue <= 90,
    remainingBuffer: Number((90 - adjustedValue).toFixed(2)),
    unit: 'seconds',
  };
}
