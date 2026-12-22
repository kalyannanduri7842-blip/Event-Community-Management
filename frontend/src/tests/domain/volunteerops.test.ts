import { shiftRosterMatcherRuleCatalog, evaluateShiftRosterMatcherPolicies, scoreShiftRosterMatcherSkillBadgeFitTelemetry } from '../../modules/volunteerops/shift-roster-matcher';
import { taskDispatchBoardRuleCatalog, evaluateTaskDispatchBoardPolicies, scoreTaskDispatchBoardSlaDeadlineTickTelemetry } from '../../modules/volunteerops/task-dispatch-board';
import { attendanceGeofenceRuleCatalog, evaluateAttendanceGeofencePolicies, scoreAttendanceGeofenceKioskQrClockinTelemetry } from '../../modules/volunteerops/attendance-geofence';
import { volunteerXpRubricRuleCatalog, evaluateVolunteerXpRubricPolicies, scoreVolunteerXpRubricReliabilityStreakTelemetry } from '../../modules/volunteerops/volunteer-xp-rubric';
import { appScreeningScoreRuleCatalog, evaluateAppScreeningScorePolicies, scoreAppScreeningScoreAvailabilityOverlapTelemetry } from '../../modules/volunteerops/app-screening-score';

describe('EventSphere volunteerops domain modules', () => {
  it('validates ShiftRosterMatcher compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of shiftRosterMatcherRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateShiftRosterMatcherPolicies(metrics);
    expect(passed.totalRules).toBe(shiftRosterMatcherRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = shiftRosterMatcherRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateShiftRosterMatcherPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreShiftRosterMatcherSkillBadgeFitTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates TaskDispatchBoard compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of taskDispatchBoardRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateTaskDispatchBoardPolicies(metrics);
    expect(passed.totalRules).toBe(taskDispatchBoardRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = taskDispatchBoardRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateTaskDispatchBoardPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreTaskDispatchBoardSlaDeadlineTickTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AttendanceGeofence compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of attendanceGeofenceRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAttendanceGeofencePolicies(metrics);
    expect(passed.totalRules).toBe(attendanceGeofenceRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = attendanceGeofenceRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAttendanceGeofencePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAttendanceGeofenceKioskQrClockinTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates VolunteerXpRubric compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of volunteerXpRubricRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateVolunteerXpRubricPolicies(metrics);
    expect(passed.totalRules).toBe(volunteerXpRubricRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = volunteerXpRubricRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateVolunteerXpRubricPolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreVolunteerXpRubricReliabilityStreakTelemetry(96, 120, 1)).toBeLessThan(96);
  });

  it('validates AppScreeningScore compliance policies and flags breaches cleanly', () => {
    const metrics: Record<string, number> = {};
    for (const rule of appScreeningScoreRuleCatalog) {
      metrics[rule.ruleId] = 98;
    }
    const passed = evaluateAppScreeningScorePolicies(metrics);
    expect(passed.totalRules).toBe(appScreeningScoreRuleCatalog.length);
    expect(passed.launchApproved).toBe(true);
    expect(passed.breachedRules.length).toBe(0);

    const firstId = appScreeningScoreRuleCatalog[0].ruleId;
    metrics[firstId] = 42;
    const failed = evaluateAppScreeningScorePolicies(metrics);
    expect(failed.launchApproved).toBe(false);
    expect(failed.breachedRules.map((r) => r.ruleId)).toContain(firstId);
    expect(scoreAppScreeningScoreAvailabilityOverlapTelemetry(96, 120, 1)).toBeLessThan(96);
  });
});
