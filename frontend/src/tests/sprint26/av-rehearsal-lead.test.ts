import { checkAvRehearsalLead } from '../../modules/sprint26/av-rehearsal-lead';

describe('checkAvRehearsalLead', () => {
  it('passes valid av_rehearsal_lead_val readings within [12, 168] hrs_prior', () => {
    const res = checkAvRehearsalLead({ targetId: 'organizer-26-a', reading: 90.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 168 and validates bounds', () => {
    expect(checkAvRehearsalLead({ targetId: 'organizer-26-b', reading: 207.0 }).passed).toBe(false);
    expect(() => checkAvRehearsalLead({ targetId: '', reading: 90.0 })).toThrow('targetId');
    expect(() => checkAvRehearsalLead({ targetId: 'organizer-26-c', reading: -2 })).toThrow('av_rehearsal_lead_val');
  });
});
