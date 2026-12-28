import { verifySavedAlertLead } from '../../modules/sprint100/saved-alert-lead';

describe('verifySavedAlertLead', () => {
  it('passes valid saved_alert_lead_val inside [4, 48] hours', () => {
    const res = verifySavedAlertLead({ subjectId: 'student-100-a', measured: 26.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 48 and invalid inputs', () => {
    expect(verifySavedAlertLead({ subjectId: 'student-100-b', measured: 59.0 }).passed).toBe(false);
    expect(() => verifySavedAlertLead({ subjectId: '', measured: 26.0 })).toThrow('subjectId');
    expect(() => verifySavedAlertLead({ subjectId: 'student-100-c', measured: -3 })).toThrow('saved_alert_lead_val');
  });
});
