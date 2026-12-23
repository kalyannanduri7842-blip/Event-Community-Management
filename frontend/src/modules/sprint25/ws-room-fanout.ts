export interface WsRoomFanoutInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface WsRoomFanoutResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'sockets';
}

/**
 * Monitors active socket subscribers per live Q&A room.
 */
export function evaluateWsRoomFanout(input: WsRoomFanoutInput): WsRoomFanoutResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite ws_room_fanout_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 1 && effectiveValue <= 2000;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((2000 - effectiveValue).toFixed(2)),
    unit: 'sockets',
  };
}
