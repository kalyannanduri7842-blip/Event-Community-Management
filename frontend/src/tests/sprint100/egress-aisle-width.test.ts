import { verifyEgressAisleWidth } from '../../modules/sprint100/egress-aisle-width';

describe('verifyEgressAisleWidth', () => {
  it('passes valid egress_aisle_width_val inside [180, 600] cm', () => {
    const res = verifyEgressAisleWidth({ subjectId: 'events-100-a', measured: 390.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 600 and invalid inputs', () => {
    expect(verifyEgressAisleWidth({ subjectId: 'events-100-b', measured: 705.0 }).passed).toBe(false);
    expect(() => verifyEgressAisleWidth({ subjectId: '', measured: 390.0 })).toThrow('subjectId');
    expect(() => verifyEgressAisleWidth({ subjectId: 'events-100-c', measured: -3 })).toThrow('egress_aisle_width_val');
  });
});
