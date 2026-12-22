import { stompFanoutRouterRuleCatalog, evaluateStompFanoutRouterPolicies, scoreStompFanoutRouterRoomShardHashTelemetry } from '../../modules/realtimecomms/stomp-fanout-router';
import { unreadWatermarkSyncRuleCatalog, evaluateUnreadWatermarkSyncPolicies, scoreUnreadWatermarkSyncCursorSeqAckTelemetry } from '../../modules/realtimecomms/unread-watermark-sync';
import { rateFloodThrottleRuleCatalog, evaluateRateFloodThrottlePolicies, scoreRateFloodThrottleSlidingBurstCapTelemetry } from '../../modules/realtimecomms/rate-flood-throttle';
import { announcementBlastRuleCatalog, evaluateAnnouncementBlastPolicies, scoreAnnouncementBlastRoleTargetFilterTelemetry } from '../../modules/realtimecomms/announcement-blast';
import { qnaUpvotedQueueRuleCatalog, evaluateQnaUpvotedQueuePolicies, scoreQnaUpvotedQueueSpeakerPanelQueueTelemetry } from '../../modules/realtimecomms/qna-upvoted-queue';

describe('EventSphere realtimecomms domain modules', () => {
  it('validates StompFanoutRouter compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of stompFanoutRouterRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateStompFanoutRouterPolicies(metrics);
    expect(passed.totalRules).toBe(stompFanoutRouterRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = stompFanoutRouterRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateStompFanoutRouterPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreStompFanoutRouterRoomShardHashTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates UnreadWatermarkSync compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of unreadWatermarkSyncRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateUnreadWatermarkSyncPolicies(metrics);
    expect(passed.totalRules).toBe(unreadWatermarkSyncRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = unreadWatermarkSyncRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateUnreadWatermarkSyncPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreUnreadWatermarkSyncCursorSeqAckTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates RateFloodThrottle compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of rateFloodThrottleRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateRateFloodThrottlePolicies(metrics);
    expect(passed.totalRules).toBe(rateFloodThrottleRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = rateFloodThrottleRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateRateFloodThrottlePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreRateFloodThrottleSlidingBurstCapTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AnnouncementBlast compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of announcementBlastRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAnnouncementBlastPolicies(metrics);
    expect(passed.totalRules).toBe(announcementBlastRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = announcementBlastRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAnnouncementBlastPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAnnouncementBlastRoleTargetFilterTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates QnaUpvotedQueue compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of qnaUpvotedQueueRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateQnaUpvotedQueuePolicies(metrics);
    expect(passed.totalRules).toBe(qnaUpvotedQueueRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = qnaUpvotedQueueRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateQnaUpvotedQueuePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreQnaUpvotedQueueSpeakerPanelQueueTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
